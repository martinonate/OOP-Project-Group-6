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
import ec.edu.espe.frmcosmoclickapp.view.CosmoClickSplash;
import ec.edu.espe.frmcosmoclickapp.view.FrmAbout;
import ec.edu.espe.frmcosmoclickapp.view.FrmAppointment;
import ec.edu.espe.frmcosmoclickapp.view.FrmCancelSale;
import ec.edu.espe.frmcosmoclickapp.view.FrmContact;
import ec.edu.espe.frmcosmoclickapp.view.FrmCustomers;
import ec.edu.espe.frmcosmoclickapp.view.FrmEmployeeMenu;
import ec.edu.espe.frmcosmoclickapp.view.FrmHistory;
import ec.edu.espe.frmcosmoclickapp.view.FrmInventory;
import ec.edu.espe.frmcosmoclickapp.view.FrmLogin;
import ec.edu.espe.frmcosmoclickapp.view.FrmMain;
import ec.edu.espe.frmcosmoclickapp.view.FrmProducts;
import ec.edu.espe.frmcosmoclickapp.view.FrmRegister;
import ec.edu.espe.frmcosmoclickapp.view.FrmRegisterDiagnosis;
import ec.edu.espe.frmcosmoclickapp.view.FrmRegisterHistory;
import ec.edu.espe.frmcosmoclickapp.view.FrmRegisterProduct;
import ec.edu.espe.frmcosmoclickapp.view.FrmRegisterSale;
import ec.edu.espe.frmcosmoclickapp.view.FrmReports;
import ec.edu.espe.frmcosmoclickapp.view.FrmRestock;
import ec.edu.espe.frmcosmoclickapp.view.FrmServices;
import ec.edu.espe.frmcosmoclickapp.view.FrmUpdateCustomer;
import ec.edu.espe.frmcosmoclickapp.view.FrmUpdateDiagnosis;
import java.awt.Component;
import java.awt.GridLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.JTextComponent;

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

    // No cache: the data is read from MongoDB every time a screen asks for it.
    // Only the username of the logged account is kept; its data is re-read from MongoDB.
    private static Account currentAccount = null;

    private static final String DB_ERROR = "No se pudo guardar en la base de datos.";

    /**
     * Runs a MongoDB write.
     *
     * @return true if it worked, false if the database failed
     */
    private static boolean save(Runnable action) {
        try {
            action.run();
            return true;
        } catch (Exception ex) {
            System.out.println("Error de base de datos: " + ex.getMessage());
            return false;
        }
    }

    // ===== Reads: always from MongoDB (no cache) =====
    private static ArrayList<Account> accounts() {
        try {
            return AccountOperation.findAll();
        } catch (Exception ex) {
            System.out.println("No se pudieron leer las cuentas: " + ex.getMessage());
            return new ArrayList<>();
        }
    }

    private static ArrayList<CatalogItem> services() {
        try {
            return ServiceOperation.findAll();
        } catch (Exception ex) {
            System.out.println("No se pudieron leer los servicios: " + ex.getMessage());
            return new ArrayList<>();
        }
    }

    private static ArrayList<Product> products() {
        try {
            return ProductOperation.findAll();
        } catch (Exception ex) {
            System.out.println("No se pudieron leer los productos: " + ex.getMessage());
            return new ArrayList<>();
        }
    }

    private static ArrayList<Appointment> bookings() {
        try {
            return AppointmentOperation.findAll(accounts());
        } catch (Exception ex) {
            System.out.println("No se pudieron leer las citas: " + ex.getMessage());
            return new ArrayList<>();
        }
    }

    private static ArrayList<PatientHistory> history() {
        try {
            return HistoryOperation.findAll();
        } catch (Exception ex) {
            System.out.println("No se pudo leer el historial: " + ex.getMessage());
            return new ArrayList<>();
        }
    }

    private static ArrayList<DiagnosticRecord> diagnostics() {
        try {
            return DiagnosticOperation.findAll();
        } catch (Exception ex) {
            System.out.println("No se pudieron leer los diagnósticos: " + ex.getMessage());
            return new ArrayList<>();
        }
    }

    private static ArrayList<Sale> sales() {
        try {
            return SaleOperation.findAll(accounts());
        } catch (Exception ex) {
            System.out.println("No se pudieron leer las ventas: " + ex.getMessage());
            return new ArrayList<>();
        }
    }

    // Next ids are taken from what is saved in the database right now
    private static int nextBookingId() {
        int next = 1;
        for (Appointment booking : bookings()) {
            next = Math.max(next, booking.getId() + 1);
        }
        return next;
    }

    private static int nextDiagnosticId() {
        int next = 1;
        for (DiagnosticRecord record : diagnostics()) {
            next = Math.max(next, record.getId() + 1);
        }
        return next;
    }

    private static int nextSaleId() {
        int next = 1;
        for (Sale sale : sales()) {
            next = Math.max(next, sale.getId() + 1);
        }
        return next;
    }

    private AppController() {
    }

    
    public static Account login(String username, String password) {
        for (Account account : accounts()) {
        if (account.getUsername().equalsIgnoreCase(username.trim())
                && account.getPassword().equals(
                        PasswordEncryption.encrypt(password))) {
            currentAccount = account;
            return account;
        }
    }
    return null;
    }

    /**
     * Validates the fields and logs in.
     *
     * @return null if the login worked, or an error message
     */
    public static String authenticate(String username, String password) {
        if (username.trim().isEmpty() || password.isEmpty()) {
            return "Ingresa tu usuario y contraseña.";
        }
        if (login(username, password) == null) {
            return "Usuario o contraseña incorrectos.";
        }
        return null;
    }

    public static void logout() {
        currentAccount = null;
    }

    /**
     * Returns the logged account with its data read again from MongoDB,
     * so a change made in the database is seen right away.
     */
    public static Account getCurrentAccount() {
        if (currentAccount == null) {
            return null;
        }
        for (Account account : accounts()) {
            if (account.getUsername().equalsIgnoreCase(currentAccount.getUsername())) {
                currentAccount = account;
                break;
            }
        }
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
        for (Account account : accounts()) {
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
    
    return null;
    
    }

    public static ArrayList<Account> getCustomers() {
        ArrayList<Account> customers = new ArrayList<>();
        for (Account account : accounts()) {
            if (!account.isEmployee()) {
                customers.add(account);
            }
        }
        return customers;
    }

    
    public static ArrayList<CatalogItem> getServices() {
        return services();
    }

    public static ArrayList<Product> getProducts() {
        return products();
    }

    
    /**
     * A customer books for themselves; an employee books for the chosen customer.
     */
    public static Account resolveBookingCustomer(Account selectedCustomer) {
        if (isEmployee()) {
            return selectedCustomer;
        }
        return currentAccount;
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
        for (Appointment booking : bookings()) {
            boolean sameDay = formatDate(booking.getDate()).equals(formatDate(date));
            if (sameDay && booking.getTime().equals(time)
                    && Appointment.STATUS_SCHEDULED.equals(booking.getStatus())) {
                return "Ese horario ya está ocupado. Elige otra hora.";
            }
        }
        Appointment booking = new Appointment(nextBookingId(), customer, date, time, serviceName);
        if (!save(() -> AppointmentOperation.create(booking))) {
            return DB_ERROR;
        }
        return null;
    }

    
    public static ArrayList<Appointment> getVisibleBookings() {
        ArrayList<Appointment> visible = new ArrayList<>();
        for (Appointment booking : bookings()) {
            if (isEmployee() || (currentAccount != null && booking.getCustomer() != null
                    && booking.getCustomer().getUsername().equalsIgnoreCase(currentAccount.getUsername()))) {
                visible.add(booking);
            }
        }
        return visible;
    }

    
    public static String cancelBooking(int bookingId) {
        for (Appointment booking : bookings()) {
            if (booking.getId() == bookingId) {
                if (Appointment.STATUS_CANCELLED.equals(booking.getStatus())) {
                    return "Esa cita ya estaba cancelada.";
                }
                if (!save(() -> AppointmentOperation.updateStatus(bookingId,
                        Appointment.STATUS_CANCELLED))) {
                    return DB_ERROR;
                }
                booking.setStatus(Appointment.STATUS_CANCELLED);
                return null;
            }
        }
        return "No se encontró la cita.";
    }

    
    public static ArrayList<PatientHistory> getHistoryFor(String username) {
        ArrayList<PatientHistory> entries = new ArrayList<>();
        for (PatientHistory entry : history()) {
            if (entry.getCustomerUsername().equalsIgnoreCase(username)) {
                entries.add(entry);
            }
        }
        return entries;
    }

    public static boolean addHistory(String username, Calendar date, String serviceName, String notes) {
        PatientHistory entry = new PatientHistory(username, date, serviceName, notes);
        if (!save(() -> HistoryOperation.create(entry))) {
            return false;
        }
        return true;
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
        if (text == null || text.trim().isEmpty()) {
            return getCustomers();
        }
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
        if (!addHistory(customer.getUsername(), Calendar.getInstance(), serviceName, notes.trim())) {
            return DB_ERROR;
        }
        return null;
    }

    public static String addDiagnostic(Account customer, String diagnosis, String recommendations) {
        if (customer == null) {
            return "Selecciona un cliente.";
        }
        if (diagnosis.trim().isEmpty()) {
            return "Escribe el diagnóstico.";
        }
        DiagnosticRecord record = new DiagnosticRecord(nextDiagnosticId(), customer.getUsername(),
                Calendar.getInstance(), diagnosis.trim(), recommendations.trim());
        if (!save(() -> DiagnosticOperation.create(record))) {
            return DB_ERROR;
        }
        return null;
    }

    public static ArrayList<DiagnosticRecord> getDiagnosticsFor(String username) {
        ArrayList<DiagnosticRecord> records = new ArrayList<>();
        for (DiagnosticRecord record : diagnostics()) {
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
        String oldDiagnosis = record.getDiagnosis();
        String oldRecommendations = record.getRecommendations();
        record.setDiagnosis(diagnosis.trim());
        record.setRecommendations(recommendations.trim());
        if (!save(() -> DiagnosticOperation.update(record))) {
            record.setDiagnosis(oldDiagnosis);
            record.setRecommendations(oldRecommendations);
            return DB_ERROR;
        }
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
        Product product = new Product(name.trim(), price, stock, minimumStock);
        if (!save(() -> {
            ProductOperation.create(product);
            InventoryOperation.record(product, InventoryOperation.MOVEMENT_INITIAL, product.getStock());
        })) {
            return DB_ERROR;
        }
        return null;
    }

    /** Deletes a product from the inventory and from the database. */
    public static String deleteProduct(Product product) {
        if (product == null) {
            return "Selecciona el producto que quieres eliminar.";
        }
        if (products().size() <= 1) {
            return "Debe quedar al menos un producto en el inventario.";
        }
        if (!save(() -> ProductOperation.delete(product.getName()))) {
            return DB_ERROR;
        }
        return null;
    }

    /** Updates price, stock and minimum stock of a product (the name stays the same). */
    public static String updateProduct(Product product, String priceText, String stockText,
            String minimumStockText) {
        if (product == null) {
            return "Selecciona el producto que quieres actualizar.";
        }
        double price = parseDecimal(priceText);
        if (price <= 0) {
            return "El precio debe ser un número mayor a 0.";
        }
        int stock = parseWhole(stockText);
        if (stock < 0) {
            return "El stock debe ser un número entero (0 o más).";
        }
        int minimumStock = parseWhole(minimumStockText);
        if (minimumStock < 0) {
            return "El stock mínimo debe ser un número entero (0 o más).";
        }
        Product current = findProduct(product.getName());
        if (current == null) {
            return "El producto ya no existe en el inventario.";
        }
        final int oldStock = current.getStock();
        final Product updated = new Product(product.getName(), price, stock, minimumStock);
        if (!save(() -> {
            ProductOperation.update(updated);
            if (stock != oldStock) {
                InventoryOperation.record(updated, InventoryOperation.MOVEMENT_ADJUSTMENT,
                        Math.abs(stock - oldStock));
            }
        })) {
            return DB_ERROR;
        }
        product.setPrice(price);
        product.setStock(stock);
        product.setMinimumStock(minimumStock);
        return null;
    }

    /** Registers a new service in the catalog and in the database. */
    public static String addService(String name, String priceText) {
        if (name.trim().isEmpty()) {
            return "Escribe el nombre del servicio.";
        }
        for (CatalogItem item : services()) {
            if (item.getName().equalsIgnoreCase(name.trim())) {
                return "Ya existe un servicio con ese nombre.";
            }
        }
        double price = parseDecimal(priceText);
        if (price <= 0) {
            return "El precio debe ser un número mayor a 0.";
        }
        CatalogItem service = new CatalogItem(name.trim(), price);
        if (!save(() -> ServiceOperation.create(service))) {
            return DB_ERROR;
        }
        return null;
    }

    /** Deletes a service from the catalog and from the database. */
    public static String deleteService(CatalogItem service) {
        if (service == null) {
            return "Selecciona el servicio que quieres eliminar.";
        }
        if (services().size() <= 1) {
            return "Debe quedar al menos un servicio en el catálogo.";
        }
        if (!save(() -> ServiceOperation.delete(service.getName()))) {
            return DB_ERROR;
        }
        return null;
    }

    /** Updates the price of a service (the name stays the same). */
    public static String updateService(CatalogItem service, String priceText) {
        if (service == null) {
            return "Selecciona el servicio que quieres actualizar.";
        }
        double price = parseDecimal(priceText);
        if (price <= 0) {
            return "El precio debe ser un número mayor a 0.";
        }
        final CatalogItem updated = new CatalogItem(service.getName(), price);
        if (!save(() -> ServiceOperation.update(updated))) {
            return DB_ERROR;
        }
        service.setPrice(price);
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
        Product current = findProduct(product.getName());
        if (current == null) {
            return "El producto ya no existe en el inventario.";
        }
        int newStock = current.getStock() + quantity;
        if (!save(() -> {
            ProductOperation.updateStock(product.getName(), newStock);
            InventoryOperation.record(new Product(product.getName(), product.getPrice(), newStock,
                    product.getMinimumStock()), InventoryOperation.MOVEMENT_RESTOCK, quantity);
        })) {
            return DB_ERROR;
        }
        product.setStock(newStock);
        return null;
    }

    public static ArrayList<Product> getLowStockProducts() {
        ArrayList<Product> low = new ArrayList<>();
        for (Product product : products()) {
            if (product.isLowStock()) {
                low.add(product);
            }
        }
        return low;
    }

    private static Product findProduct(String name) {
        for (Product product : products()) {
            if (product.getName().equalsIgnoreCase(name.trim())) {
                return product;
            }
        }
        return null;
    }

    private static CatalogItem findService(String name) {
        for (CatalogItem service : services()) {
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
        for (Product product : products()) {
            labels.add(LABEL_PRODUCT + product.getName());
        }
        for (CatalogItem service : services()) {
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

    /** Current VAT in Ecuador (percentage). The employee can change it in the sale screen. */
    public static final double DEFAULT_VAT_RATE = 15;

    public static String addSale(Account customer, String itemLabel, String quantityText, String vatText,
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
        double vatRate = parseDecimal(vatText);
        if (vatRate < 0 || vatRate > 100) {
            return "El IVA debe ser un número entre 0 y 100.";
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
        double subtotal = quantity * unitPrice;
        double total = Sale.calculateTotal(subtotal, vatRate);
        if (amount < total) {
            return String.format("El monto recibido ($ %.2f) es menor al total con IVA ($ %.2f).", amount, total);
        }
        Sale sale = new Sale(nextSaleId(), customer, type, name, quantity, unitPrice, vatRate,
                Calendar.getInstance(), new Payment(paymentMethod, amount));
        final Product soldProduct = product;
        if (!save(() -> {
            SaleOperation.create(sale);
            PaymentOperation.create(sale);
            if (soldProduct != null) {
                int newStock = soldProduct.getStock() - quantity;
                ProductOperation.updateStock(soldProduct.getName(), newStock);
                InventoryOperation.record(new Product(soldProduct.getName(), soldProduct.getPrice(),
                        newStock, soldProduct.getMinimumStock()), InventoryOperation.MOVEMENT_SALE,
                        quantity);
            }
        })) {
            return DB_ERROR;
        }
        if (product != null) {
            product.setStock(product.getStock() - quantity);
        }
        return null;
    }

    public static ArrayList<Sale> getSales() {
        return sales();
    }

    public static Sale getLastSale() {
        ArrayList<Sale> all = sales();
        if (all.isEmpty()) {
            return null;
        }
        return all.get(all.size() - 1);
    }

    public static double getLastSaleChange() {
        Sale sale = getLastSale();
        if (sale == null) {
            return 0;
        }
        return sale.getPayment().getAmount() - sale.getTotal();
    }

   
    public static String cancelSale(int saleId) {
        for (Sale sale : sales()) {
            if (sale.getId() == saleId) {
                if (Sale.STATUS_CANCELLED.equals(sale.getStatus())) {
                    return "Esa venta ya estaba cancelada.";
                }
                final Product product = Sale.TYPE_PRODUCT.equals(sale.getItemType())
                        ? findProduct(sale.getItemName()) : null;
                if (!save(() -> {
                    SaleOperation.updateStatus(saleId, Sale.STATUS_CANCELLED);
                    PaymentOperation.updateStatus(saleId, Sale.STATUS_CANCELLED);
                    if (product != null) {
                        int newStock = product.getStock() + sale.getQuantity();
                        ProductOperation.updateStock(product.getName(), newStock);
                        InventoryOperation.record(new Product(product.getName(), product.getPrice(),
                                newStock, product.getMinimumStock()),
                                InventoryOperation.MOVEMENT_SALE_CANCELLED, sale.getQuantity());
                    }
                })) {
                    return DB_ERROR;
                }
                sale.setStatus(Sale.STATUS_CANCELLED);
                if (product != null) {
                    product.setStock(product.getStock() + sale.getQuantity());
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

    /**
     * Opens the spa location in the default browser.
     *
     * @return null if the map was opened, or an error message
     */
    public static String openSpaMap() {
        try {
            String query = java.net.URLEncoder.encode(SPA_ADDRESS + " " + SPA_REFERENCE,
                    java.nio.charset.StandardCharsets.UTF_8);
            java.awt.Desktop.getDesktop().browse(
                    new java.net.URI("https://www.google.com/maps/search/?api=1&query=" + query));
            return null;
        } catch (Exception ex) {
            return "No se pudo abrir el mapa en este equipo.";
        }
    }

    // ===== Reportes =====
    public static final String REPORT_PAYMENTS = "Reporte de pagos";
    public static final String REPORT_INVENTORY = "Reporte de inventario";
    public static final String REPORT_CUSTOMERS = "Reporte de clientes";

    public static String[] getReportHeaders(String report) {
        if (REPORT_PAYMENTS.equals(report)) {
            return new String[]{"Venta", "Cliente", "Artículo", "Método", "Subtotal", "IVA %", "Total", "Estado", "Fecha"};
        }
        if (REPORT_CUSTOMERS.equals(report)) {
            return new String[]{"Nombre", "Usuario", "Correo", "Teléfono"};
        }
        return new String[]{"Producto", "Precio", "Stock", "Stock mínimo", "Estado"};
    }

    public static ArrayList<String[]> buildReportRows(String report, String method) {
        ArrayList<String[]> rows = new ArrayList<>();
        if (REPORT_PAYMENTS.equals(report)) {
            for (Sale sale : sales()) {
                boolean included = "Todos".equals(method)
                        || sale.getPayment().getMethod().equalsIgnoreCase(method);
                if (included) {
                    rows.add(new String[]{String.valueOf(sale.getId()),
                        sale.getCustomer().getFullName(), sale.getItemName(),
                        sale.getPayment().getMethod(), String.format("%.2f", sale.getSubtotal()),
                        String.format("%.2f", sale.getVatRate()), String.format("%.2f", sale.getTotal()),
                        sale.getStatus(), formatDate(sale.getDate())});
                }
            }
        } else if (REPORT_CUSTOMERS.equals(report)) {
            for (Account customer : getCustomers()) {
                rows.add(new String[]{customer.getFullName(), customer.getUsername(),
                    customer.getEmail(), customer.getPhone()});
            }
        } else {
            for (Product product : products()) {
                rows.add(new String[]{product.getName(), String.format("%.2f", product.getPrice()),
                    String.valueOf(product.getStock()), String.valueOf(product.getMinimumStock()),
                    product.isLowStock() ? "Stock bajo" : "Normal"});
            }
        }
        return rows;
    }

    public static double calculatePaymentsTotal(String method) {
        double total = 0;
        for (Sale sale : sales()) {
            boolean included = "Todos".equals(method)
                    || sale.getPayment().getMethod().equalsIgnoreCase(method);
            if (included && Sale.STATUS_PAID.equals(sale.getStatus())) {
                total = total + sale.getTotal();
            }
        }
        return total;
    }

    public static String getReportSummary(String report, String method, int rowCount) {
        if (REPORT_PAYMENTS.equals(report)) {
            return String.format("Registros: %d   |   Total vendido (ventas pagadas): $ %.2f",
                    rowCount, calculatePaymentsTotal(method));
        }
        if (REPORT_CUSTOMERS.equals(report)) {
            return "Total de clientes: " + rowCount;
        }
        return "Registros: " + rowCount;
    }

    public static String getReportPdfFileName(String report) {
        String stamp = java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmm"));
        return "Reporte_" + report.replaceAll("[^A-Za-z0-9]+", "_") + "_" + stamp + ".pdf";
    }

    public static java.io.File ensurePdfExtension(java.io.File file) {
        if (file.getName().toLowerCase().endsWith(".pdf")) {
            return file;
        }
        return new java.io.File(file.getParentFile(), file.getName() + ".pdf");
    }

    /**
     * Generates the selected report as a PDF file.
     *
     * @return null if the PDF was saved, or an error message
     */
    public static String exportReportToPdf(String report, String method, java.io.File file) {
        ArrayList<String[]> rows = buildReportRows(report, method);
        if (rows.isEmpty()) {
            return "No hay datos para exportar.";
        }
        String[] headers = getReportHeaders(report);
        String now = java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

        com.lowagie.text.Document pdf = new com.lowagie.text.Document(
                com.lowagie.text.PageSize.A4.rotate(), 36, 36, 36, 36);
        try (java.io.FileOutputStream out = new java.io.FileOutputStream(file)) {
            com.lowagie.text.pdf.PdfWriter.getInstance(pdf, out);
            pdf.open();

            com.lowagie.text.Font titleFont = new com.lowagie.text.Font(
                    com.lowagie.text.Font.HELVETICA, 18, com.lowagie.text.Font.BOLD);
            com.lowagie.text.Font textFont = new com.lowagie.text.Font(
                    com.lowagie.text.Font.HELVETICA, 10);
            com.lowagie.text.Font headFont = new com.lowagie.text.Font(
                    com.lowagie.text.Font.HELVETICA, 10, com.lowagie.text.Font.BOLD, java.awt.Color.WHITE);

            com.lowagie.text.Paragraph heading = new com.lowagie.text.Paragraph(report + " - CosmoClick", titleFont);
            heading.setSpacingAfter(4);
            pdf.add(heading);
            pdf.add(new com.lowagie.text.Paragraph("Generado: " + now, textFont));
            com.lowagie.text.Paragraph summary = new com.lowagie.text.Paragraph(
                    getReportSummary(report, method, rows.size()), textFont);
            summary.setSpacingAfter(10);
            pdf.add(summary);

            com.lowagie.text.pdf.PdfPTable table = new com.lowagie.text.pdf.PdfPTable(headers.length);
            table.setWidthPercentage(100);
            table.setHeaderRows(1);
            for (String header : headers) {
                com.lowagie.text.pdf.PdfPCell cell = new com.lowagie.text.pdf.PdfPCell(
                        new com.lowagie.text.Phrase(header, headFont));
                cell.setBackgroundColor(new java.awt.Color(120, 60, 130));
                cell.setPadding(5);
                table.addCell(cell);
            }
            for (String[] row : rows) {
                for (String value : row) {
                    com.lowagie.text.pdf.PdfPCell cell = new com.lowagie.text.pdf.PdfPCell(
                            new com.lowagie.text.Phrase(value == null ? "" : value, textFont));
                    cell.setPadding(4);
                    table.addCell(cell);
                }
            }
            pdf.add(table);
            pdf.close();
            if (REPORT_PAYMENTS.equals(report)) {
                save(() -> PaymentReportOperation.create(report, method, rows.size(),
                        calculatePaymentsTotal(method), file.getName(), currentAccount));
            } else if (REPORT_CUSTOMERS.equals(report)) {
                save(() -> CustomerReportOperation.create(report, rows.size(),
                        file.getName(), currentAccount));
            } else {
                save(() -> InventoryReportOperation.create(report, rows.size(),
                        getLowStockProducts().size(), file.getName(), currentAccount));
            }
            return null;
        } catch (java.io.IOException | com.lowagie.text.DocumentException ex) {
            return "No se pudo generar el PDF: " + ex.getMessage();
        }
    }

    private static void showWarning(Component parent, String message, String title) {
        JOptionPane.showMessageDialog(parent, message, title, JOptionPane.WARNING_MESSAGE);
    }

    private static void showInfo(Component parent, String message, String title) {
        JOptionPane.showMessageDialog(parent, message, title, JOptionPane.INFORMATION_MESSAGE);
    }

    private static boolean confirm(Component parent, String message, String title) {
        return JOptionPane.showConfirmDialog(parent, message, title,
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    private static void navigate(JFrame current, JFrame next) {
        current.dispose();
        next.setVisible(true);
    }

    private static boolean requireLogin(JFrame current) {
        if (isLoggedIn()) {
            return true;
        }
        showInfo(current, "Inicia sesión para usar esta opción.", "Sesión requerida");
        openLogin(current);
        return false;
    }

    public static void openSplash(JFrame current) {
        navigate(current, new CosmoClickSplash());
    }

    public static void openMain(JFrame current) {
        navigate(current, new FrmMain());
    }

    public static void openLogin(JFrame current) {
        navigate(current, new FrmLogin());
    }

    public static void openRegister(JFrame current) {
        navigate(current, new FrmRegister());
    }

    public static void openProducts(JFrame current) {
        navigate(current, new FrmProducts());
    }

    public static void openAbout(JFrame current) {
        navigate(current, new FrmAbout());
    }

    public static void openContact(JFrame current) {
        navigate(current, new FrmContact());
    }

    public static void openAppointment(JFrame current) {
        navigate(current, new FrmAppointment());
    }

    public static void openAppointmentRequiringLogin(JFrame current) {
        if (requireLogin(current)) {
            openAppointment(current);
        }
    }

    public static void openHistory(JFrame current) {
        navigate(current, new FrmHistory());
    }

    public static void openHistoryRequiringLogin(JFrame current) {
        if (requireLogin(current)) {
            openHistory(current);
        }
    }

    public static void openEmployeeMenu(JFrame current) {
        navigate(current, new FrmEmployeeMenu());
    }

    public static void openCustomers(JFrame current) {
        navigate(current, new FrmCustomers());
    }

    public static void openUpdateCustomer(JFrame current) {
        navigate(current, new FrmUpdateCustomer());
    }

    public static void openRegisterHistory(JFrame current) {
        navigate(current, new FrmRegisterHistory());
    }

    public static void openRegisterDiagnosis(JFrame current) {
        navigate(current, new FrmRegisterDiagnosis());
    }

    public static void openUpdateDiagnosis(JFrame current) {
        navigate(current, new FrmUpdateDiagnosis());
    }

    public static void openRegisterProduct(JFrame current) {
        navigate(current, new FrmRegisterProduct());
    }

    public static void openInventory(JFrame current) {
        navigate(current, new FrmInventory());
    }

    public static void openServices(JFrame current) {
        navigate(current, new FrmServices());
    }

    public static void openRestock(JFrame current) {
        navigate(current, new FrmRestock());
    }

    public static void openRegisterSale(JFrame current) {
        navigate(current, new FrmRegisterSale());
    }

    public static void openCancelSale(JFrame current) {
        navigate(current, new FrmCancelSale());
    }

    public static void openReports(JFrame current) {
        navigate(current, new FrmReports());
    }

    public static void clearFields(JTextComponent... fields) {
        for (JTextComponent field : fields) {
            field.setText("");
        }
    }

    public static void resetSaleFields(JTextComponent quantity, JTextComponent amount) {
        quantity.setText("1");
        amount.setText("");
    }

    public static void clearSelection(JTable table) {
        table.clearSelection();
    }

    /** @return true if the login worked (and the main screen was opened). */
    public static boolean loginAction(JFrame current, String username, String password) {
        String error = authenticate(username, password);
        if (error != null) {
            JOptionPane.showMessageDialog(current, error, "No se pudo iniciar sesión",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        openMain(current);
        return true;
    }

    /** @return true if the account was created (and the login screen was opened). */
    public static boolean registerAction(JFrame current, String fullName, String email, String phone,
            String username, String password, String confirm, boolean employeeSelected,
            String employeeCode) {
        String role = Account.ROLE_CUSTOMER;
        if (employeeSelected) {
            role = Account.ROLE_EMPLOYEE;
        }
        String error = register(fullName, email, phone, username, password, confirm, role, employeeCode);
        if (error != null) {
            showWarning(current, error, "No se pudo crear la cuenta");
            return false;
        }
        showInfo(current, "Cuenta creada. Ahora puedes iniciar sesión.", "Listo");
        openLogin(current);
        return true;
    }

    public static void logoutAction(JFrame current) {
        logout();
        openLogin(current);
    }

    public static void showMapAction(Component parent) {
        String error = openSpaMap();
        if (error != null) {
            showWarning(parent, error, "Mapa");
        }
    }
    
    /** @return true if the booking was saved. */
    public static boolean saveBookingAction(Component parent, Account selectedCustomer, Calendar date,
            String time, String serviceName) {
        if (isEmployee() && selectedCustomer == null) {
            showWarning(parent, "Todavía no hay clientes registrados.", "Agendar cita");
            return false;
        }
        String error = addBooking(resolveBookingCustomer(selectedCustomer), date, time, serviceName);
        if (error != null) {
            showWarning(parent, error, "No se pudo guardar");
            return false;
        }
        showInfo(parent, "Cita guardada para el " + formatDate(date) + " a las " + time + ".",
                "Cita agendada");
        return true;
    }

    /** @return true if the booking was cancelled. */
    public static boolean cancelBookingAction(Component parent, Appointment booking) {
        if (booking == null) {
            showInfo(parent, "Selecciona en la lista la cita que quieres cancelar.", "Cancelar cita");
            return false;
        }
        if (!confirm(parent, "¿Cancelar la cita del " + formatDate(booking.getDate())
                + " a las " + booking.getTime() + "?", "Cancelar cita")) {
            return false;
        }
        String error = cancelBooking(booking.getId());
        if (error != null) {
            showWarning(parent, error, "Cancelar cita");
            return false;
        }
        return true;
    }

    /** @return true if the customer was deleted. */
    public static boolean deleteCustomerAction(Component parent, String username) {
        if (username == null) {
            showWarning(parent, "Selecciona un cliente de la tabla.", "Falta seleccionar");
            return false;
        }
        if (!confirm(parent, "¿Eliminar al cliente \"" + username + "\"? Esta acción no se puede deshacer.",
                "Confirmar")) {
            return false;
        }
        String error = deleteCustomer(username);
        if (error != null) {
            JOptionPane.showMessageDialog(parent, error, "No se pudo eliminar", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        JOptionPane.showMessageDialog(parent, "Cliente eliminado.");
        return true;
    }

    /** @return the customers found, or null if the person closed the search box. */
    public static ArrayList<Account> searchCustomersAction(Component parent) {
        String text = JOptionPane.showInputDialog(parent, "Escribe el nombre o usuario a buscar:");
        if (text == null) {
            return null;
        }
        return searchCustomers(text);
    }

    /** @return true if the data was updated. */
    public static boolean updateCustomerAction(Component parent, Account customer, String fullName,
            String email, String phone) {
        String error = updateCustomer(customer, fullName, email, phone);
        if (error != null) {
            showWarning(parent, error, "No se pudo guardar");
            return false;
        }
        showInfo(parent, "Los datos del cliente se actualizaron.", "Listo");
        return true;
    }

    public static boolean saveHistoryAction(Component parent, Account customer, String serviceName,
            String notes) {
        String error = addHistoryEntry(customer, serviceName, notes);
        if (error != null) {
            showWarning(parent, error, "No se pudo guardar");
            return false;
        }
        showInfo(parent, "El historial del paciente se guardó.", "Listo");
        return true;
    }

    public static boolean saveDiagnosticAction(Component parent, Account customer, String diagnosis,
            String recommendations) {
        String error = addDiagnostic(customer, diagnosis, recommendations);
        if (error != null) {
            showWarning(parent, error, "No se pudo guardar");
            return false;
        }
        showInfo(parent, "El diagnóstico se guardó.", "Listo");
        return true;
    }

    public static boolean updateDiagnosticAction(Component parent, DiagnosticRecord record,
            String diagnosis, String recommendations) {
        String error = updateDiagnostic(record, diagnosis, recommendations);
        if (error != null) {
            showWarning(parent, error, "No se pudo guardar");
            return false;
        }
        showInfo(parent, "El diagnóstico se actualizó.", "Listo");
        return true;
    }

    public static boolean saveProductAction(Component parent, String name, String priceText,
            String stockText, String minimumStockText) {
        String error = addProduct(name, priceText, stockText, minimumStockText);
        if (error != null) {
            showWarning(parent, error, "No se pudo guardar");
            return false;
        }
        showInfo(parent, "El producto se registró en el inventario.", "Listo");
        return true;
    }

    /** @return true if the product was updated. */
    public static boolean updateProductAction(Component parent, Product product) {
        if (product == null) {
            showInfo(parent, "Selecciona en la tabla el producto que quieres actualizar.", "Actualizar producto");
            return false;
        }
        JTextField txtPrice = new JTextField(String.format(java.util.Locale.US, "%.2f", product.getPrice()));
        JTextField txtStock = new JTextField(String.valueOf(product.getStock()));
        JTextField txtMinimum = new JTextField(String.valueOf(product.getMinimumStock()));
        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.add(new JLabel("Producto:"));
        panel.add(new JLabel(product.getName()));
        panel.add(new JLabel("Precio ($):"));
        panel.add(txtPrice);
        panel.add(new JLabel("Stock:"));
        panel.add(txtStock);
        panel.add(new JLabel("Stock mínimo:"));
        panel.add(txtMinimum);
        int option = JOptionPane.showConfirmDialog(parent, panel, "Actualizar producto",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (option != JOptionPane.OK_OPTION) {
            return false;
        }
        String error = updateProduct(product, txtPrice.getText(), txtStock.getText(), txtMinimum.getText());
        if (error != null) {
            showWarning(parent, error, "No se pudo actualizar");
            return false;
        }
        showInfo(parent, "El producto se actualizó.", "Listo");
        return true;
    }

    /** @return true if the product was deleted. */
    public static boolean deleteProductAction(Component parent, Product product) {
        if (product == null) {
            showInfo(parent, "Selecciona en la tabla el producto que quieres eliminar.", "Eliminar producto");
            return false;
        }
        if (!confirm(parent, "¿Eliminar el producto \"" + product.getName() + "\"?\nEsta acción no se puede deshacer.",
                "Eliminar producto")) {
            return false;
        }
        String error = deleteProduct(product);
        if (error != null) {
            showWarning(parent, error, "No se pudo eliminar");
            return false;
        }
        showInfo(parent, "El producto se eliminó.", "Listo");
        return true;
    }

    /** @return true if the service was registered. */
    public static boolean saveServiceAction(Component parent, String name, String priceText) {
        String error = addService(name, priceText);
        if (error != null) {
            showWarning(parent, error, "No se pudo guardar");
            return false;
        }
        showInfo(parent, "El servicio se registró.", "Listo");
        return true;
    }

    /** @return true if the service was updated. */
    public static boolean updateServiceAction(Component parent, CatalogItem service) {
        if (service == null) {
            showInfo(parent, "Selecciona en la tabla el servicio que quieres actualizar.", "Actualizar servicio");
            return false;
        }
        JTextField txtPrice = new JTextField(String.format(java.util.Locale.US, "%.2f", service.getPrice()));
        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.add(new JLabel("Servicio:"));
        panel.add(new JLabel(service.getName()));
        panel.add(new JLabel("Precio ($):"));
        panel.add(txtPrice);
        int option = JOptionPane.showConfirmDialog(parent, panel, "Actualizar servicio",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (option != JOptionPane.OK_OPTION) {
            return false;
        }
        String error = updateService(service, txtPrice.getText());
        if (error != null) {
            showWarning(parent, error, "No se pudo actualizar");
            return false;
        }
        showInfo(parent, "El servicio se actualizó.", "Listo");
        return true;
    }

    /** @return true if the service was deleted. */
    public static boolean deleteServiceAction(Component parent, CatalogItem service) {
        if (service == null) {
            showInfo(parent, "Selecciona en la tabla el servicio que quieres eliminar.", "Eliminar servicio");
            return false;
        }
        if (!confirm(parent, "¿Eliminar el servicio \"" + service.getName() + "\"?\nEsta acción no se puede deshacer.",
                "Eliminar servicio")) {
            return false;
        }
        String error = deleteService(service);
        if (error != null) {
            showWarning(parent, error, "No se pudo eliminar");
            return false;
        }
        showInfo(parent, "El servicio se eliminó.", "Listo");
        return true;
    }

    public static boolean restockAction(Component parent, Product product, String quantityText) {
        String error = restockProduct(product, quantityText);
        if (error != null) {
            showWarning(parent, error, "No se pudo guardar");
            return false;
        }
        showInfo(parent, "Producto reabastecido. Stock actual: " + product.getStock() + ".", "Listo");
        return true;
    }

    public static boolean saveSaleAction(Component parent, Account customer, String itemLabel,
            String quantityText, String vatText, String method, String amountText) {
        String error = addSale(customer, itemLabel, quantityText, vatText, method, amountText);
        if (error != null) {
            showWarning(parent, error, "No se pudo guardar");
            return false;
        }
        Sale sale = getLastSale();
        showInfo(parent, String.format("Venta registrada.\nSubtotal: $ %.2f\nIVA (%.2f%%): $ %.2f\nTotal: $ %.2f\nCambio: $ %.2f",
                sale.getSubtotal(), sale.getVatRate(), sale.getVatAmount(), sale.getTotal(),
                getLastSaleChange()), "Venta registrada");
        return true;
    }

    public static boolean cancelSaleAction(Component parent, Sale sale) {
        if (sale == null) {
            showInfo(parent, "Selecciona en la lista la venta que quieres cancelar.", "Cancelar venta");
            return false;
        }
        if (!confirm(parent, "¿Cancelar la venta N° " + sale.getId() + " por $ "
                + String.format("%.2f", sale.getTotal()) + "?", "Cancelar venta")) {
            return false;
        }
        String error = cancelSale(sale.getId());
        if (error != null) {
            showWarning(parent, error, "No se pudo cancelar");
            return false;
        }
        return true;
    }

    public static DefaultTableModel buildReportModel(String report, String method) {
        DefaultTableModel model = new DefaultTableModel(getReportHeaders(report), 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (String[] row : buildReportRows(report, method)) {
            model.addRow(row);
        }
        return model;
    }

    /** Asks where to save the file and downloads the report as a PDF. */
    public static void downloadReportAction(Component parent, String report, String method) {
        if (buildReportRows(report, method).isEmpty()) {
            showWarning(parent, "No hay datos para exportar.", "Aviso");
            return;
        }
        javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
        chooser.setDialogTitle("Guardar reporte como PDF");
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivo PDF (*.pdf)", "pdf"));
        chooser.setSelectedFile(new java.io.File(getReportPdfFileName(report)));
        if (chooser.showSaveDialog(parent) != javax.swing.JFileChooser.APPROVE_OPTION) {
            return;
        }
        java.io.File file = ensurePdfExtension(chooser.getSelectedFile());
        if (file.exists() && !confirm(parent, "El archivo ya existe. \u00bfDesea reemplazarlo?", "Confirmar")) {
            return;
        }
        String error = exportReportToPdf(report, method, file);
        if (error != null) {
            JOptionPane.showMessageDialog(parent, error, "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        showInfo(parent, "PDF guardado en:\n" + file.getAbsolutePath(), "Listo");
    }
}
