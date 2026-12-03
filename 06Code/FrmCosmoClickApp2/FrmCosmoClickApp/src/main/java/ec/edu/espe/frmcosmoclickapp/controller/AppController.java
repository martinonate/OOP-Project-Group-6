package ec.edu.espe.frmcosmoclickapp.controller;

import ec.edu.espe.frmcosmoclickapp.model.Account;
import ec.edu.espe.frmcosmoclickapp.model.Appointment;
import ec.edu.espe.frmcosmoclickapp.model.CatalogItem;
import ec.edu.espe.frmcosmoclickapp.model.DiagnosticRecord;
import ec.edu.espe.frmcosmoclickapp.model.PatientHistory;
import ec.edu.espe.frmcosmoclickapp.model.Payment;
import ec.edu.espe.frmcosmoclickapp.model.Product;
import ec.edu.espe.frmcosmoclickapp.model.Sale;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

/**
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class AppController {

    
    public static final String SPA_NAME = "MaGaby Home Spa";
    public static final String SPA_ADDRESS = "Av. Río Zamora y Acceso 5";
    public static final String SPA_REFERENCE = "Cerca del Redondel";
    public static final String SPA_PHONE = "099 1753 495";            
    public static final String SPA_EMAIL = "Gabriela.maldonado.jara@gmail.com";      
    public static final String SPA_HOURS = "Lunes a viernes 9:00 - 18:00"; 

    
    public static final String EMPLOYEE_CODE = "Magaby123";

    public static final String[] HOURS = {"09:00", "10:00", "11:00", "12:00", "13:00",
        "14:00", "15:00", "16:00", "17:00"};

    private static ArrayList<Account> accounts = new ArrayList<>();
    private static ArrayList<Appointment> bookings = new ArrayList<>();
    private static ArrayList<PatientHistory> history = new ArrayList<>();
    private static ArrayList<CatalogItem> services = new ArrayList<>();
    private static ArrayList<Product> products = new ArrayList<>();
    private static ArrayList<DiagnosticRecord> diagnostics = new ArrayList<>();
    private static ArrayList<Sale> sales = new ArrayList<>();
    private static Account currentAccount = null;
    private static int nextBookingId = 1;
    private static int nextDiagnosticId = 1;
    private static int nextSaleId = 1;

    static {
        loadCatalog();
        loadAccounts();
    }

    private static void loadAccounts() {
        try {
            accounts.addAll(AccountOperation.findAll());
        } catch (Exception ex) {
            System.out.println("No se pudieron cargar las cuentas: " + ex.getMessage());
        }
    }

    private AppController() {
    }

    
    public static Account login(String username, String password) {
        for (Account account : accounts) {
        if (account.getUsername().equalsIgnoreCase(username.trim())
                && account.getPassword().equals(
                        PasswordEncryption.encrypt(password))) {
            currentAccount = account;
            return account;
        }
    }
    return null;
    }

    public static void logout() {
        currentAccount = null;
    }

    public static Account getCurrentAccount() {
        return currentAccount;
    }

    public static boolean isLoggedIn() {
        return currentAccount != null;
    }

    public static boolean isEmployee() {
        return currentAccount != null && currentAccount.isEmployee();
    }

    public static String register(String fullName, String email, String phone, String username,
            String password, String confirm, String role, String employeeCode) {
        if (fullName.trim().isEmpty() || email.trim().isEmpty() || phone.trim().isEmpty()
                || username.trim().isEmpty() || password.isEmpty()) {
            return "Completa todos los campos.";
        }
        if (!email.contains("@") || !email.contains(".")) {
            return "El correo no es válido.";
        }
        if (!phone.trim().matches("[0-9]{7,10}")) {
            return "El teléfono debe tener entre 7 y 10 dígitos.";
        }
        if (password.length() < 4) {
            return "La contraseña debe tener al menos 4 caracteres.";
        }
        if (!password.equals(confirm)) {
            return "Las contraseñas no coinciden.";
        }
        for (Account account : accounts) {
            if (account.getUsername().equalsIgnoreCase(username.trim())) {
                return "Ese usuario ya existe, elige otro.";
            }
        }
        if (Account.ROLE_EMPLOYEE.equals(role) && !EMPLOYEE_CODE.equals(employeeCode)) {
            return "La contraseña de empleado es incorrecta.";
        }
        
    String cleanUsername = username.trim().toLowerCase();
    Account newAccount = new Account(fullName.trim(), email.trim(), phone.trim(),
        cleanUsername, PasswordEncryption.encrypt(password), role);
    
    try {
        AccountOperation.create(newAccount);
    } catch (Exception ex) {
        return "No se pudo guardar en la base de datos.";
    }
    
    accounts.add(newAccount);
    return null;
    
    }

    public static ArrayList<Account> getCustomers() {
        ArrayList<Account> customers = new ArrayList<>();
        for (Account account : accounts) {
            if (!account.isEmployee()) {
                customers.add(account);
            }
        }
        return customers;
    }

    
    public static ArrayList<CatalogItem> getServices() {
        return services;
    }

    public static ArrayList<Product> getProducts() {
        return products;
    }

    
    public static String addBooking(Account customer, Calendar date, String time, String serviceName) {
        if (customer == null) {
            return "Selecciona un cliente.";
        }
        if (date == null) {
            return "Selecciona una fecha en el calendario.";
        }
        if (date.before(today())) {
            return "No puedes agendar una cita en una fecha pasada.";
        }
        for (Appointment booking : bookings) {
            boolean sameDay = formatDate(booking.getDate()).equals(formatDate(date));
            if (sameDay && booking.getTime().equals(time)
                    && Appointment.STATUS_SCHEDULED.equals(booking.getStatus())) {
                return "Ese horario ya está ocupado. Elige otra hora.";
            }
        }
        bookings.add(new Appointment(nextBookingId, customer, date, time, serviceName));
        nextBookingId++;
        return null;
    }

    
    public static ArrayList<Appointment> getVisibleBookings() {
        ArrayList<Appointment> visible = new ArrayList<>();
        for (Appointment booking : bookings) {
            if (isEmployee() || booking.getCustomer() == currentAccount) {
                visible.add(booking);
            }
        }
        return visible;
    }

    
    public static String cancelBooking(int bookingId) {
        for (Appointment booking : bookings) {
            if (booking.getId() == bookingId) {
                if (Appointment.STATUS_CANCELLED.equals(booking.getStatus())) {
                    return "Esa cita ya estaba cancelada.";
                }
                booking.setStatus(Appointment.STATUS_CANCELLED);
                return null;
            }
        }
        return "No se encontró la cita.";
    }

    
    public static ArrayList<PatientHistory> getHistoryFor(String username) {
        ArrayList<PatientHistory> entries = new ArrayList<>();
        for (PatientHistory entry : history) {
            if (entry.getCustomerUsername().equalsIgnoreCase(username)) {
                entries.add(entry);
            }
        }
        return entries;
    }

    public static void addHistory(String username, Calendar date, String serviceName, String notes) {
        history.add(new PatientHistory(username, date, serviceName, notes));
    }

    public static String updateCustomer(Account customer, String fullName, String email, String phone) {
        if (customer == null) {
            return "Selecciona un cliente.";
        }
        if (fullName.trim().isEmpty() || email.trim().isEmpty() || phone.trim().isEmpty()) {
            return "Completa todos los campos.";
        }
        if (!email.contains("@") || !email.contains(".")) {
            return "El correo no es válido.";
        }
        if (!phone.trim().matches("[0-9]{7,10}")) {
            return "El teléfono debe tener entre 7 y 10 dígitos.";
        }
        customer.setFullName(fullName.trim());
        customer.setEmail(email.trim());
        customer.setPhone(phone.trim());
        
        try {
            AccountOperation.update(customer);
        } catch (Exception ex) {
            return "No se pudo guardar en la base de datos.";
        }
        return null;
    }
    
    public static ArrayList<Account> searchCustomers(String text) {
        try {
            return AccountOperation.searchCustomers(text);
        } catch (Exception ex) {
            return new ArrayList<>();
        }
    }

    public static String deleteCustomer(String username) {
        try {
            AccountOperation.delete(username);
        } catch (Exception ex) {
            return "No se pudo eliminar de la base de datos.";
        }
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getUsername().equalsIgnoreCase(username)) {
                accounts.remove(i);
                break;
            }
        }
        return null;
    }
    
    public static String addHistoryEntry(Account customer, String serviceName, String notes) {
        if (customer == null) {
            return "Selecciona un cliente.";
        }
        if (serviceName == null) {
            return "Selecciona el servicio realizado.";
        }
        if (notes.trim().isEmpty()) {
            return "Escribe las observaciones.";
        }
        addHistory(customer.getUsername(), Calendar.getInstance(), serviceName, notes.trim());
        return null;
    }

    public static String addDiagnostic(Account customer, String diagnosis, String recommendations) {
        if (customer == null) {
            return "Selecciona un cliente.";
        }
        if (diagnosis.trim().isEmpty()) {
            return "Escribe el diagnóstico.";
        }
        diagnostics.add(new DiagnosticRecord(nextDiagnosticId, customer.getUsername(),
                Calendar.getInstance(), diagnosis.trim(), recommendations.trim()));
        nextDiagnosticId++;
        return null;
    }

    public static ArrayList<DiagnosticRecord> getDiagnosticsFor(String username) {
        ArrayList<DiagnosticRecord> records = new ArrayList<>();
        for (DiagnosticRecord record : diagnostics) {
            if (record.getCustomerUsername().equalsIgnoreCase(username)) {
                records.add(record);
            }
        }
        return records;
    }

    public static String updateDiagnostic(DiagnosticRecord record, String diagnosis, String recommendations) {
        if (record == null) {
            return "Selecciona el diagnóstico que quieres actualizar.";
        }
        if (diagnosis.trim().isEmpty()) {
            return "Escribe el diagnóstico.";
        }
        record.setDiagnosis(diagnosis.trim());
        record.setRecommendations(recommendations.trim());
        return null;
    }

    public static String addProduct(String name, String priceText, String stockText, String minimumStockText) {
        if (name.trim().isEmpty()) {
            return "Escribe el nombre del producto.";
        }
        if (findProduct(name) != null) {
            return "Ya existe un producto con ese nombre.";
        }
        double price = parseDecimal(priceText);
        if (price <= 0) {
            return "El precio debe ser un número mayor a 0.";
        }
        int stock = parseWhole(stockText);
        if (stock < 0) {
            return "El stock inicial debe ser un número entero (0 o más).";
        }
        int minimumStock = parseWhole(minimumStockText);
        if (minimumStock < 0) {
            return "El stock mínimo debe ser un número entero (0 o más).";
        }
        products.add(new Product(name.trim(), price, stock, minimumStock));
        return null;
    }

    public static String restockProduct(Product product, String quantityText) {
        if (product == null) {
            return "Selecciona un producto.";
        }
        int quantity = parseWhole(quantityText);
        if (quantity <= 0) {
            return "La cantidad debe ser un número entero mayor a 0.";
        }
        product.setStock(product.getStock() + quantity);
        return null;
    }

    public static ArrayList<Product> getLowStockProducts() {
        ArrayList<Product> low = new ArrayList<>();
        for (Product product : products) {
            if (product.isLowStock()) {
                low.add(product);
            }
        }
        return low;
    }

    private static Product findProduct(String name) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(name.trim())) {
                return product;
            }
        }
        return null;
    }

    private static CatalogItem findService(String name) {
        for (CatalogItem service : services) {
            if (service.getName().equalsIgnoreCase(name.trim())) {
                return service;
            }
        }
        return null;
    }

    private static final String LABEL_PRODUCT = Sale.TYPE_PRODUCT + ": ";
    private static final String LABEL_SERVICE = Sale.TYPE_SERVICE + ": ";

    public static ArrayList<String> getSaleItemLabels() {
        ArrayList<String> labels = new ArrayList<>();
        for (Product product : products) {
            labels.add(LABEL_PRODUCT + product.getName());
        }
        for (CatalogItem service : services) {
            labels.add(LABEL_SERVICE + service.getName());
        }
        return labels;
    }

    public static double getItemPrice(String itemLabel) {
        if (itemLabel == null) {
            return 0;
        }
        if (itemLabel.startsWith(LABEL_PRODUCT)) {
            Product product = findProduct(itemLabel.substring(LABEL_PRODUCT.length()));
            if (product != null) {
                return product.getPrice();
            }
        } else if (itemLabel.startsWith(LABEL_SERVICE)) {
            CatalogItem service = findService(itemLabel.substring(LABEL_SERVICE.length()));
            if (service != null) {
                return service.getPrice();
            }
        }
        return 0;
    }

    public static String addSale(Account customer, String itemLabel, String quantityText,
            String paymentMethod, String amountText) {
        if (customer == null) {
            return "Selecciona un cliente.";
        }
        if (itemLabel == null) {
            return "Selecciona el producto o servicio.";
        }
        int quantity = parseWhole(quantityText);
        if (quantity <= 0) {
            return "La cantidad debe ser un número entero mayor a 0.";
        }
        double amount = parseDecimal(amountText);
        if (amount <= 0) {
            return "Escribe el monto recibido.";
        }

        String type;
        String name;
        Product product = null;
        if (itemLabel.startsWith(LABEL_PRODUCT)) {
            type = Sale.TYPE_PRODUCT;
            name = itemLabel.substring(LABEL_PRODUCT.length());
            product = findProduct(name);
            if (product == null) {
                return "No se encontró el producto.";
            }
            if (product.getStock() < quantity) {
                return "No hay stock suficiente. Disponible: " + product.getStock() + ".";
            }
        } else {
            type = Sale.TYPE_SERVICE;
            name = itemLabel.substring(LABEL_SERVICE.length());
        }
        double unitPrice = getItemPrice(itemLabel);
        double total = quantity * unitPrice;
        if (amount < total) {
            return String.format("El monto recibido ($ %.2f) es menor al total ($ %.2f).", amount, total);
        }
        if (product != null) {
            product.setStock(product.getStock() - quantity);
        }
        sales.add(new Sale(nextSaleId, customer, type, name, quantity, unitPrice,
                Calendar.getInstance(), new Payment(paymentMethod, amount)));
        nextSaleId++;
        return null;
    }

    public static ArrayList<Sale> getSales() {
        return sales;
    }

    public static Sale getLastSale() {
        if (sales.isEmpty()) {
            return null;
        }
        return sales.get(sales.size() - 1);
    }

   
    public static String cancelSale(int saleId) {
        for (Sale sale : sales) {
            if (sale.getId() == saleId) {
                if (Sale.STATUS_CANCELLED.equals(sale.getStatus())) {
                    return "Esa venta ya estaba cancelada.";
                }
                sale.setStatus(Sale.STATUS_CANCELLED);
                if (Sale.TYPE_PRODUCT.equals(sale.getItemType())) {
                    Product product = findProduct(sale.getItemName());
                    if (product != null) {
                        product.setStock(product.getStock() + sale.getQuantity());
                    }
                }
                return null;
            }
        }
        return "No se encontró la venta.";
    }

    private static double parseDecimal(String text) {
        try {
            return Double.parseDouble(text.trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            return -1;
        }
    }

    private static int parseWhole(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException ex) {
            return -1;
        }
    }

    public static String formatDate(Calendar date) {
        return new SimpleDateFormat("dd/MM/yyyy").format(date.getTime());
    }

    public static Calendar today() {
        Calendar now = Calendar.getInstance();
        now.set(Calendar.HOUR_OF_DAY, 0);
        now.set(Calendar.MINUTE, 0);
        now.set(Calendar.SECOND, 0);
        now.set(Calendar.MILLISECOND, 0);
        return now;
    }

    private static void loadCatalog() {
        services.add(new CatalogItem("Limpieza Facial Profunda", 45, "limpieza-facial.png"));
        services.add(new CatalogItem("Hidratación Facial Intensa", 50, "hidratacion-facial.png"));
        services.add(new CatalogItem("Piel de Porcelana", 60, "piel-porcelana.png"));
        services.add(new CatalogItem("Detox Facial", 40, "detox-facial.png"));
        services.add(new CatalogItem("Mascarilla LED Facial", 35, "mascarilla-led.png"));
        services.add(new CatalogItem("Radiofrecuencia Facial", 70, "radiofrecuencia.png"));
        services.add(new CatalogItem("Modelado Corporal", 80, "modelado-corporal.png"));
        services.add(new CatalogItem("Cintura Perfecta", 65, "cintura-perfecta.png"));
        services.add(new CatalogItem("Control de Celulitis", 60, "control-celulitis.png"));
        services.add(new CatalogItem("Glúteos Firmes", 55, "gluteos-firmes.png"));
        services.add(new CatalogItem("Poder de Glúteos (Glute Power)", 70, "glute-power.png"));
        services.add(new CatalogItem("Camuflaje de Estrías", 90, "camuflaje-estrias.png"));
        services.add(new CatalogItem("Revitalización Capilar", 50, "revitalizacion-capilar.png"));
        services.add(new CatalogItem("Mesoterapia Capilar", 75, "mesoterapia-capilar.png"));
        services.add(new CatalogItem("Dermapen Capilar", 70, "dermapen-capilar.png"));
        services.add(new CatalogItem("Exosomas Capilares", 120, "exosomas-capilares.png"));

        
        products.add(new Product("Crema hidratante facial", 18.50, 10, 3));
        products.add(new Product("Sérum de vitamina C", 25, 8, 3));
        products.add(new Product("Protector solar SPF 50", 20, 12, 4));
        products.add(new Product("Mascarilla purificante", 12, 2, 5));
        products.add(new Product("Aceite capilar nutritivo", 15, 9, 3));
        products.add(new Product("Crema reafirmante corporal", 22, 6, 2));
    }
}
