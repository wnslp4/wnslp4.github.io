// GalleryApp.java — отдельный Java-файл с галереей картинок
// Сохрани как GalleryApp.java и запусти

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GalleryApp {
    
    // Внутренний класс для хранения информации о картинке
    static class Image {
        private String url;
        private String title;
        
        public Image(String url, String title) {
            this.url = url;
            this.title = title;
        }
        
        public String getUrl() { return url; }
        public String getTitle() { return title; }
        
        @Override
        public String toString() {
            return "🖼️ " + title + " → " + url;
        }
    }
    
    // Список картинок (галерея)
    private List<Image> gallery;
    private Scanner scanner;
    
    public GalleryApp() {
        gallery = new ArrayList<>();
        scanner = new Scanner(System.in);
        loadDefaultImages();
    }
    
    // Загружаем стандартные картинки (для примера)
    private void loadDefaultImages() {
        gallery.add(new Image("https://images.unsplash.com/photo-1500462918059-b1a0cb512f1d?w=400", "🌈 Радужный пейзаж"));
        gallery.add(new Image("https://images.unsplash.com/photo-1519681393784-d120267933ba?w=400", "🌟 Звёздное небо"));
        gallery.add(new Image("https://images.unsplash.com/photo-1506744038136-46273834b3fb?w=400", "🏔️ Горы и солнце"));
        gallery.add(new Image("https://images.unsplash.com/photo-1504384308090-c894fdcc538d?w=400", "☕ Уютный кофе"));
        gallery.add(new Image("https://images.unsplash.com/photo-1493962853295-0fd70327578a?w=400", "🌿 Природа"));
        gallery.add(new Image("https://images.unsplash.com/photo-1518837695005-2083093ee35b?w=400", "🌊 Море и закат"));
        gallery.add(new Image("https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=400", "🏖️ Пляж"));
        gallery.add(new Image("https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=400", "🌲 Лес"));
    }
    
    // Отобразить все картинки
    public void showGallery() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🖼️  ГАЛЕРЕЯ КАРТИНОК  🖼️");
        System.out.println("=".repeat(60));
        
        if (gallery.isEmpty()) {
            System.out.println("❌ Галерея пуста! Добавь картинки.");
            return;
        }
        
        for (int i = 0; i < gallery.size(); i++) {
            Image img = gallery.get(i);
            System.out.printf("[%d] %s%n", i + 1, img);
        }
        
        System.out.println("\n📊 Всего картинок: " + gallery.size());
        System.out.println("=".repeat(60));
    }
    
    // Добавить новую картинку
    public void addImage() {
        System.out.println("\n📤 ДОБАВЛЕНИЕ НОВОЙ КАРТИНКИ");
        System.out.print("Введите название: ");
        String title = scanner.nextLine().trim();
        
        System.out.print("Введите URL картинки: ");
        String url = scanner.nextLine().trim();
        
        if (title.isEmpty() || url.isEmpty()) {
            System.out.println("❌ Название и URL не могут быть пустыми!");
            return;
        }
        
        gallery.add(new Image(url, title));
        System.out.println("✅ Картинка \"" + title + "\" добавлена!");
    }
    
    // Удалить картинку по индексу
    public void removeImage() {
        if (gallery.isEmpty()) {
            System.out.println("❌ Галерея пуста, нечего удалять!");
            return;
        }
        
        showGallery();
        System.out.print("Введите номер картинки для удаления: ");
        try {
            int index = Integer.parseInt(scanner.nextLine()) - 1;
            if (index >= 0 && index < gallery.size()) {
                Image removed = gallery.remove(index);
                System.out.println("🗑️ Удалена: " + removed.getTitle());
            } else {
                System.out.println("❌ Неверный номер!");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Введи число!");
        }
    }
    
    // Очистить всю галерею
    public void clearGallery() {
        if (gallery.isEmpty()) {
            System.out.println("❌ Галерея уже пуста!");
            return;
        }
        
        System.out.print("⚠️ Точно очистить все картинки? (y/n): ");
        String answer = scanner.nextLine().trim().toLowerCase();
        if (answer.equals("y") || answer.equals("да")) {
            gallery.clear();
            System.out.println("🗑️ Галерея полностью очищена!");
        } else {
            System.out.println("❌ Отмена");
        }
    }
    
    // Сбросить к стандартному набору
    public void resetGallery() {
        gallery.clear();
        loadDefaultImages();
        System.out.println("🔄 Галерея сброшена к стандартному набору!");
    }
    
    // Показать увеличенную картинку (симуляция)
    public void viewImage() {
        if (gallery.isEmpty()) {
            System.out.println("❌ Галерея пуста!");
            return;
        }
        
        showGallery();
        System.out.print("Введите номер картинки для просмотра: ");
        try {
            int index = Integer.parseInt(scanner.nextLine()) - 1;
            if (index >= 0 && index < gallery.size()) {
                Image img = gallery.get(index);
                System.out.println("\n🔍 УВЕЛИЧЕННОЕ ФОТО");
                System.out.println("📌 Название: " + img.getTitle());
                System.out.println("🔗 URL: " + img.getUrl());
                System.out.println("💡 (открой URL в браузере, чтобы увидеть фото)");
                System.out.println("=".repeat(40));
            } else {
                System.out.println("❌ Неверный номер!");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Введи число!");
        }
    }
    
    // Главное меню
    public void start() {
        System.out.println("\n🎉 ПРИВЕТ! Это ГАЛЕРЕЯ plsnw (67-й сайт в Java) 🎉");
        
        while (true) {
            System.out.println("\n📋 МЕНЮ:");
            System.out.println("  1. Показать все картинки");
            System.out.println("  2. Добавить картинку");
            System.out.println("  3. Удалить картинку");
            System.out.println("  4. Очистить галерею");
            System.out.println("  5. Сбросить к стандарту");
            System.out.println("  6. Посмотреть картинку (увеличенно)");
            System.out.println("  0. Выйти");
            System.out.print("👉 Выбери действие: ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    showGallery();
                    break;
                case "2":
                    addImage();
                    break;
                case "3":
                    removeImage();
                    break;
                case "4":
                    clearGallery();
                    break;
                case "5":
                    resetGallery();
                    break;
                case "6":
                    viewImage();
                    break;
                case "0":
                    System.out.println("👋 Пока! Спасибо, что использовал галерею!");
                    scanner.close();
                    return;
                default:
                    System.out.println("❌ Неверный выбор, попробуй снова!");
            }
        }
    }
    
    // ТОЧКА ВХОДА — запуск программы
    public static void main(String[] args) {
        GalleryApp app = new GalleryApp();
        app.start();
    }
}