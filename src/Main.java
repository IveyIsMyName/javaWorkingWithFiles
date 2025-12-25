
void main() {
    Path filePath = Paths.get("simple.txt");
    String content = "Hello World";

    try {
        Files.write(
                filePath,
                content.getBytes(),
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
        );
        System.out.println("Файл успешно создан/перезаписан");
    } catch (IOException e) {
        System.out.println("Ошибка при записи файла: " + e.getMessage());
    }

    //--------------------------------------------------//

    Path filePath2 = Paths.get("log.txt");
    String newEntry = "Новая запись в логе: " + java.time.LocalDateTime.now();

    try {
        Files.write(
                filePath2,
                List.of(newEntry),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
    } catch (IOException e) {
        System.out.println("Ошибка при добавлении записи: " + e.getMessage());
    }

    //--------------------------------------------------//

    Path filePath3 = Paths.get("report.txt");
    String content2 = "Это содержимое нового файла report.txt";

    try {
        Files.write(
                filePath3,
                content2.getBytes(),
                StandardOpenOption.CREATE_NEW
        );
        System.out.println("Файл report.txt успешно создан");
    } catch (FileAlreadyExistsException e) {
        System.out.println("Файл уже существует");
    } catch (IOException e) {
        System.out.println("Произошла ошибка: " + e.getMessage());
    }
}
