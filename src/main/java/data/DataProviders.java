package data;


import model.Data;
import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider
    public static Object[][] userData()
    {
        return new Object[][]
        {
            {
                "Richa3" , "Richa@9078"
            },
        };
    }
    @DataProvider
    public static Object[][] addProduct() {

        Data data = new Data();
        data.setYear(12);
        data.setPrice(12);
        data.setCPU_model("1");
        data.setHard_disk_size("1");
        return new Object[][]{
                {"Richa", data},

        };
    }
    @DataProvider
    public static Object[][] updateProduct() {

        Data data = new Data();
        data.setYear(12);
        data.setPrice(12);
        data.setCPU_model("1");
        data.setHard_disk_size("1");
        return new Object[][]{
                {"Shubham", data},

        };
    }
    @DataProvider
    public static Object[][] patchProduct()
    {
        return new Object[][]
                {
                        {
                                "tytytytytyt8"
                        },
                };
    }
}



