package uis.iot.admin.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import uis.iot.admin.dto.requests.AppForm;
import uis.iot.admin.dto.responses.AppDetail;
import uis.iot.admin.models.App;
import uis.iot.admin.repositories.AppRepository;

@Service
public class AppServiceI implements AppService {

    @Autowired
    private AppRepository appRepository;


    @Override
    public List<AppDetail> getAppListByUserId(Long userId) {
        Iterable<App> apps = appRepository.findByUserId(userId);
        List<AppDetail> appList = new ArrayList<>();

        apps.forEach(app -> {
            AppDetail appDetail = new AppDetail();
            appDetail.setEntity(app);
            appList.add(appDetail);
        });

        return appList;
    }

    @Override
    public AppDetail getAppDetail(Long appId) {
        App app = appRepository.findById(appId).get();
        if(app != null){
            AppDetail appDetail = new AppDetail();
            appDetail.setEntity(app);
            return appDetail;
        }
        return null;        
    }

    @Override
    public AppDetail createApp(AppForm appForm) {
        App app = appForm.getEntity();
        app = appRepository.save(app);
        AppDetail appDetail = new AppDetail();
        appDetail.setEntity(app);
        return appDetail;
    }

    @Override
    public AppDetail updateApp(Long appId,AppForm appForm) {
        App app = appRepository.findById(appId).get();
        if(app != null){
            app.setAppName(appForm.getAppName());
            app = appRepository.save(app);
            AppDetail appDetail = new AppDetail();
            appDetail.setEntity(appRepository.save(app));
            return appDetail;
        }
        return null;
    }

    @Override
    public void deleteApp(Long appId) {
        appRepository.deleteById(appId);
    }
    
    
}
