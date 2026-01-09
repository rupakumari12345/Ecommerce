<<<<<<< HEAD
package com.chs.service;public interface TrackingService {
=======
package com.chs.service;


import com.chs.model.Order;
import com.chs.model.Tracking;

import java.util.List;


public interface TrackingService {

    Tracking creattracking(Tracking tracking);
    List<Tracking> getAllTracking();
    Tracking gettracingById(String id);
    Tracking updatedata(Tracking tracking);
    void storetrackingFororder(String tracking_id,Order order);


>>>>>>> 5219237c89596dcb636cc74bf53c36d55b02ef54
}
