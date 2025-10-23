public class RedRecordProcessor {
    public static void main(String[] args) {
        // 1892
        TextProcessor y1892States = new TextProcessor("RedRecordIdaBWells.txt", "the following states:", "Of this number 160 were of Negro descent. Four of them were lynched in New");
        DataSet extracted1892States = y1892States.processSummary("State");
        extracted1892States.sort("State");
        CSV out = new CSV("1892_States", extracted1892States);
        out.writeFile();
        
        TextProcessor y1892Crimes = new TextProcessor("RedRecordIdaBWells.txt", "wide range. They are as follows:", "In the case of the boy and girl above referred to, their father, named");
        DataSet extracted1892Crimes = y1892Crimes.processSummary("Crime");
        extracted1892Crimes.sort("Crime");
        out = new CSV("1892_Crimes", extracted1892Crimes);
        out.writeFile();
        
        // 1893
        TextProcessor y1893 = new TextProcessor("RedRecordIdaBWells.txt", "LYNCH-LAW STATISTICS", "OFFENSES CHARGED ARE AS FOLLOWS");
        DataSet extracted1893 = y1893.processList();
        extracted1893.sort("City");
        extracted1893.sort("State",true);
        extracted1893.sortDate();
        out = new CSV("1893", extracted1893);
        out.writeFile();
        
        out = new CSV("1893_States", extracted1893.summarizeData("State"));
        out.writeFile();
        
        extracted1893.sort("Crime");
        out = new CSV("1893_Crimes", extracted1893.summarizeData("Crime"));
        out.writeFile();
        

        // 1894
        TextProcessor y1894 = new TextProcessor("RedRecordIdaBWells.txt", "LYNCHING RECORD FOR 1894", "OFFENSES CHARGED FOR LYNCHING");
        DataSet extracted1894 = y1894.processList();
        extracted1893.sort("City");
        extracted1894.sort("State",true);
        extracted1894.sortDate();
        out = new CSV("1894", extracted1894);
        out.writeFile();

        out = new CSV("1894_States", extracted1894.summarizeData("State"));
        out.writeFile();
        
        extracted1894.sort("Crime");
        out = new CSV("1894_Crimes", extracted1894.summarizeData("Crime"));
        out.writeFile();
    }
}
