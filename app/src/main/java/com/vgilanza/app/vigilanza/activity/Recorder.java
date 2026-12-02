package com.vgilanza.app.vigilanza.activity;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

public class Recorder extends Service {
    public Recorder() {
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
