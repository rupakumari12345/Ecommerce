package com.chs.module;

<<<<<<< HEAD
import com.mongodb.client.model.Collation;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
=======
import lombok.Data;
>>>>>>> 5219237c89596dcb636cc74bf53c36d55b02ef54

import java.util.ArrayList;
import java.util.List;

@Data
<<<<<<< HEAD

=======
>>>>>>> 5219237c89596dcb636cc74bf53c36d55b02ef54
public class Tracking  {

    private String Tracking_id;
    public String Estimated_Delivery_Time;
    public String Shipping_By;
    public String Status;
<<<<<<< HEAD

}
=======
    private List<Order> trackingList = new ArrayList<>();




}

>>>>>>> 5219237c89596dcb636cc74bf53c36d55b02ef54
