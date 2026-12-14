package ui;

import model.Movie;
import service.MovieReader;
import service.MovieService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private final Scanner scanner = new Scanner(System.in);
    private final MovieReader reader = new MovieReader();
    private final MovieService service = new MovieService();

    private List<Movie> movies = new ArrayList<>();

    public void showMenu() {
        System.out.println("\n========== MOVIE COLLECTION ==========");
        System.out.println("1. Загрузить JSON-файл");
        System.out.println("2. Показать все фильмы");
        System.out.println("3. Поиск по точному названию");
        System.out.println("4. Поиск по частичному названию");
        System.out.println("5. Сортировка по году");
        System.out.println("6. Сортировка по названию");
        System.out.println("7. Сортировка по режиссёру");
        System.out.println("8. Поиск по актёру");
        System.out.println("9. Поиск по режиссёру");
        System.out.println("10. Поиск по году");
        System.out.println("11. Фильмы и роли актёра");
        System.out.println("12. Все актёры и их роли");
        System.out.println("0. Выход");
        System.out.print("Выберите действие: ");
    }

    public void start() {
        while (true) {
            showMenu();

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> loadMovies();

                case "2" -> service.showAllMovies(movies);

                case "3" -> {
                    System.out.print("Введите точное название фильма: ");
                    String name = scanner.nextLine().trim();
                    showSearchResults(service.findByExactName(movies, name));
                }

                case "4" -> {
                    System.out.print("Введите часть названия фильма: ");
                    String name = scanner.nextLine().trim();
                    showSearchResults(service.findByPartialName(movies, name));
                }

                case "5" -> service.showAllMovies(
                        service.sortByYear(movies, chooseSortOrder())
                );

                case "6" -> service.showAllMovies(
                        service.sortByName(movies, chooseSortOrder())
                );

                case "7" -> service.showAllMovies(
                        service.sortByDirector(movies, chooseSortOrder())
                );

                case "8" -> {
                    System.out.print("Введите имя актёра: ");
                    String name = scanner.nextLine().trim();
                    showSearchResults(service.findByActor(movies, name));
                }

                case "9" -> {
                    System.out.print("Введите имя режиссёра: ");
                    String name = scanner.nextLine().trim();
                    showSearchResults(service.findByDirector(movies, name));
                }

                case "10" -> {
                    System.out.print("Введите год выпуска: ");

                    try {
                        int year = Integer.parseInt(scanner.nextLine().trim());
                        showSearchResults(service.findByYear(movies, year));
                    } catch (NumberFormatException e) {
                        System.out.println("Ошибка! Введите год цифрами.");
                    }
                }

                case "11" -> {
                    System.out.print("Введите имя актёра: ");
                    String name = scanner.nextLine().trim();
                    service.showActorRoles(movies, name);
                }

                case "12" -> service.showAllActorRoles(movies);

                case "0" -> {
                    System.out.println("Программа завершена.");
                    return;
                }

                default -> System.out.println("Неверный выбор!");
            }
        }
    }

    private void loadMovies() {
        System.out.print("Введите путь к JSON-файлу: ");
        String filePath = scanner.nextLine().trim();

        try {
            movies = reader.readMovies(filePath).getMovies();

            System.out.println("Фильмы успешно загружены!");
            System.out.println("Количество фильмов: " + movies.size());

        } catch (IOException e) {
            System.out.println("Ошибка загрузки: " + e.getMessage());
        }
    }

    private boolean chooseSortOrder() {
        while (true) {
            System.out.println("1. По возрастанию");
            System.out.println("2. По убыванию");
            System.out.print("Выберите направление: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                return true;
            }

            if (choice.equals("2")) {
                return false;
            }

            System.out.println("Неверный выбор! Введите 1 или 2.");
        }
    }

    private void showSearchResults(List<Movie> foundMovies) {
        if (foundMovies.isEmpty()) {
            System.out.println("Фильмы не найдены!");
            return;
        }

        System.out.println("Найдено фильмов: " + foundMovies.size());
        System.out.println("1. Без сортировки");
        System.out.println("2. Сортировать по году");
        System.out.println("3. Сортировать по названию");
        System.out.println("4. Сортировать по режиссёру");
        System.out.print("Выберите действие: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1" -> service.showAllMovies(foundMovies);

            case "2" -> service.showAllMovies(
                    service.sortByYear(foundMovies, chooseSortOrder())
            );

            case "3" -> service.showAllMovies(
                    service.sortByName(foundMovies, chooseSortOrder())
            );

            case "4" -> service.showAllMovies(
                    service.sortByDirector(foundMovies, chooseSortOrder())
            );

            default -> System.out.println("Неверный выбор!");
        }
    }
}