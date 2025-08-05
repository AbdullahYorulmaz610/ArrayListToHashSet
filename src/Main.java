import java.util.*;

public class Main {

    // İki ArrayList-in kəsişməsini tapan metod
    public static HashSet<Integer> findCommonElements(ArrayList<Integer> list1, ArrayList<Integer> list2) {

        System.out.println("🔍 KƏSIŞMƏ TAPICI BAŞLAYIR:");
        System.out.println("List1: " + list1);
        System.out.println("List2: " + list2);
        System.out.println("---");

        // Nəticə üçün HashSet yaradırıq
        HashSet<Integer> commonElements = new HashSet<>();

        // Birinci list-i HashSet-ə çeviririk (sürətli axtarış üçün)
        HashSet<Integer> set1 = new HashSet<>(list1);
        System.out.println("✅ List1-i HashSet-ə çevirdik: " + set1);
        System.out.println("Dublicatlar avtomatik silindi");
        System.out.println("---");

        System.out.println("🔄 List2-nin hər elementini yoxlayırıq:");

        // List2-nin hər elementini yoxlayırıq
        for (int i = 0; i < list2.size(); i++) {
            Integer element = list2.get(i);

            System.out.println("Element: " + element);

            // Bu element set1-də varmı?
            if (set1.contains(element)) {
                System.out.println("  ✅ " + element + " set1-də var → Ümumi elementdir!");
                commonElements.add(element);
                System.out.println("  → commonElements-ə əlavə edildi: " + commonElements);
            } else {
                System.out.println("  ❌ " + element + " set1-də yoxdur → Ümumi deyil");
            }
            System.out.println();
        }

        System.out.println("🎯 SON NƏTİCƏ:");
        System.out.println("Ümumi elementlər: " + commonElements);
        System.out.println("Ümumi element sayı: " + commonElements.size());

        return commonElements;
    }

    // Alternativ metod - daha qısa kod
    public static HashSet<Integer> findCommonElementsShort(ArrayList<Integer> list1, ArrayList<Integer> list2) {
        HashSet<Integer> set1 = new HashSet<>(list1);
        HashSet<Integer> commonElements = new HashSet<>();

        for (Integer element : list2) {
            if (set1.contains(element)) {
                commonElements.add(element);
            }
        }

        return commonElements;
    }

    // HashSet niyə istifadə etdiyimizi izah edən metod
    public static void explainWhyHashSet() {
        System.out.println("🤔 NİYƏ HASHSET İSTİFADƏ EDİRİK?");
        System.out.println();

        ArrayList<Integer> testList = new ArrayList<>();
        testList.add(1); testList.add(2); testList.add(3); testList.add(4); testList.add(5);

        System.out.println("📋 ArrayList ilə axtarış:");
        System.out.println("• list.contains(3) → Bütün elementləri bir-bir yoxlayır");
        System.out.println("• 1000 element varsa, ən pis halda 1000 dəfə yoxlayır");
        System.out.println("• Vaxt: O(n) - yavaş");
        System.out.println();

        HashSet<Integer> testSet = new HashSet<>(testList);

        System.out.println("⚡ HashSet ilə axtarış:");
        System.out.println("• set.contains(3) → Dərhal tapır (hash table)");
        System.out.println("• 1000 element olsa da, 1 addımda tapır");
        System.out.println("• Vaxt: O(1) - çox sürətli");
        System.out.println();

        System.out.println("💡 Ona görə:");
        System.out.println("• List1-i HashSet-ə çeviririk");
        System.out.println("• List2-nin elementlərini HashSet-də axtarırıq");
        System.out.println("• Çox sürətli kəsişmə tapırıq!");
        System.out.println("========================\n");
    }

    // Test senariləri
    public static void runTests() {
        System.out.println("🧪 TEST SENARİLƏRİ:\n");

        // Test 1: Normal kəsişmə
        System.out.println("TEST 1 - Normal kəsişmə:");
        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(3, 4, 5, 6, 7));
        HashSet<Integer> result1 = findCommonElements(list1, list2);
        System.out.println("========================\n");

        // Test 2: Dublikat elementlər
        System.out.println("TEST 2 - Dublikat elementlər:");
        ArrayList<Integer> list3 = new ArrayList<>(Arrays.asList(1, 2, 2, 3, 3));
        ArrayList<Integer> list4 = new ArrayList<>(Arrays.asList(2, 2, 3, 4, 4));
        HashSet<Integer> result2 = findCommonElements(list3, list4);
        System.out.println("========================\n");

        // Test 3: Kəsişmə yoxdur
        System.out.println("TEST 3 - Kəsişmə yoxdur:");
        ArrayList<Integer> list5 = new ArrayList<>(Arrays.asList(1, 2, 3));
        ArrayList<Integer> list6 = new ArrayList<>(Arrays.asList(4, 5, 6));
        HashSet<Integer> result3 = findCommonElements(list5, list6);
        System.out.println("========================\n");

        // Test 4: Tam eyni listlər
        System.out.println("TEST 4 - Tam eyni listlər:");
        ArrayList<Integer> list7 = new ArrayList<>(Arrays.asList(1, 2, 3));
        ArrayList<Integer> list8 = new ArrayList<>(Arrays.asList(1, 2, 3));
        HashSet<Integer> result4 = findCommonElements(list7, list8);
        System.out.println("========================\n");
    }

    public static void main(String[] args) {

        System.out.println("🔗 İKİ ARRAYLİST-İN KƏSİŞMƏSİ TAPİCİ 🔗\n");

        explainWhyHashSet();
        runTests();

        System.out.println("📋 XÜLASƏ:");
        System.out.println("✅ HashSet sürətli axtarış təmin edir");
        System.out.println("✅ Dublikat elementlər avtomatik silinir");
        System.out.println("✅ Kəsişmədə olan bütün ümumi elementlər tapılır");
        System.out.println("✅ Nəticə HashSet formatında qaytarılır");

        System.out.println("\n🎯 METOD QISA VERSİYASI:");
        System.out.println("HashSet<Integer> set1 = new HashSet<>(list1);");
        System.out.println("HashSet<Integer> result = new HashSet<>();");
        System.out.println("for (Integer elem : list2) {");
        System.out.println("    if (set1.contains(elem)) result.add(elem);");
        System.out.println("}");
    }
}