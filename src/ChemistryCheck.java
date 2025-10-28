/**
 * Kelas ChemistryCheck digunakan untuk menghitung tingkat kecocokan dua orang
 * berdasarkan skor minat, kepribadian, dan hobi.
 */
public class ChemistryCheck {
    String name1, name2;
    int interestScore, personalityScore, hobbyScore;

    // Constructor
    public ChemistryCheck(String name1, String name2, int interestScore, int personalityScore, int hobbyScore) {
        this.name1 = name1;
        this.name2 = name2;
        this.interestScore = interestScore;
        this.personalityScore = personalityScore;
        this.hobbyScore = hobbyScore;
    }

    // Method perhitungan chemistry
    public double calculateChemistry() {
        return (interestScore + personalityScore + hobbyScore) / 3.0;
    }

    // Method hasil akhir
    public String getResultMessage() {
        double score = calculateChemistry();
        if (score >= 75) return "Cocok banget 💕";
        else if (score >= 50) return "Masih bisa diusahakan 😅";
        else return "Kurang cocok, tapi siapa tahu jodoh 😄";
    }
}
