public class Experiement {
    String summary;
    Measurement[] measurement = new Measurement[10];

    void addMeasurement(String note, double value, String unit)
    {
        for (int i = 0; i < measurement.length; i++)
        {
            if (measurement[i] == null){
                measurement[i] = new Measurement();
                measurement[i].setMeasurementDetails(note, value, unit);
                break;
            }
        }
    }
    
    String experimentReport() {
        String result = "\n"+summary+"\nMeasurements:";
        for (int i=0; i < measurement.length; i++) {
            if (measurement[i] == null) { break; }
            result += "\n\t" + (i+1) + " " + measurement[i].note+
                    "\t"+measurement[i].value + " " + measurement[i].unit;
        }
        return result;
    }
}