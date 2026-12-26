package mark.via.service;

import android.app.Service;
import android.content.Intent;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.IBinder;
import defpackage.dg0;
import defpackage.he3;
import defpackage.ld2;
import defpackage.lz1;
import defpackage.pd2;
import defpackage.q20;
import defpackage.td2;
import defpackage.tv2;
import defpackage.vc2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mark.via.service.ReadAloudService;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class ReadAloudService extends Service implements lz1 {
    public ld2 c;
    public pd2 e;
    public boolean m;
    public List n;
    public AudioManager o;
    public AudioDeviceCallback p = null;

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public class a extends AudioDeviceCallback {
        public a() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            vc2.a(ReadAloudService.this.getApplicationContext(), null);
        }
    }

    public static /* synthetic */ void b(ReadAloudService readAloudService, boolean z) {
        readAloudService.getClass();
        he3.a("stop service: %s", Boolean.valueOf(z));
        try {
            tv2.a(readAloudService, z ? 1 : 2);
            readAloudService.stopSelf();
        } catch (Exception e) {
            he3.j(e);
        }
    }

    @Override // defpackage.lz1
    public void a(td2 td2Var) {
        g(td2Var);
    }

    public final void c(Runnable runnable) {
        if (this.m) {
            runnable.run();
            return;
        }
        List arrayList = this.n;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.n = arrayList;
        }
        arrayList.add(runnable);
    }

    public final void d() {
        this.m = true;
        List list = this.n;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.n.clear();
        this.n = null;
    }

    public final void e(td2 td2Var) {
        this.e.b(this, td2Var);
    }

    public final void f(final boolean z) {
        c(new Runnable() { // from class: sd2
            @Override // java.lang.Runnable
            public final void run() {
                ReadAloudService.b(this.c, z);
            }
        });
    }

    public final void g(td2 td2Var) {
        this.e.c(td2Var);
        if (td2Var.g()) {
            f(true);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.e = new pd2(this);
        dg0 dg0VarN = dg0.n(this);
        this.c = dg0VarN;
        dg0VarN.h(this);
        AudioManager audioManager = (AudioManager) q20.i(this, AudioManager.class);
        this.o = audioManager;
        if (Build.VERSION.SDK_INT >= 23 && audioManager != null) {
            a aVar = new a();
            this.p = aVar;
            this.o.registerAudioDeviceCallback(aVar, null);
        }
        e(this.c.c());
        d();
    }

    @Override // android.app.Service
    public void onDestroy() {
        AudioManager audioManager;
        AudioDeviceCallback audioDeviceCallback;
        if (Build.VERSION.SDK_INT >= 23 && (audioManager = this.o) != null && (audioDeviceCallback = this.p) != null) {
            audioManager.unregisterAudioDeviceCallback(audioDeviceCallback);
        }
        this.c.d(this);
        super.onDestroy();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        String action = intent == null ? null : intent.getAction();
        if (action != null && this.c != null) {
            he3.a("action: %s", action);
            switch (action) {
                case "mark.via.receiver.ReadAloudReceiver.PAUSE":
                    if (this.c.i(intent.getStringExtra("id"))) {
                        f(false);
                        break;
                    }
                    break;
                case "mark.via.receiver.ReadAloudReceiver.PLAY":
                    td2 td2VarE = this.c.e(intent.getStringExtra("id"));
                    if (td2VarE != null) {
                        int intExtra = intent.getIntExtra("index", -9999);
                        if (intExtra != -9999) {
                            td2VarE.i(intExtra);
                        } else if (td2VarE.g()) {
                            td2VarE.i(0);
                        }
                        if (!td2VarE.g() && this.c.j(td2VarE.b())) {
                            g(td2VarE);
                        }
                        break;
                    }
                    break;
                case "mark.via.receiver.ReadAloudReceiver.STOP":
                    this.c.b();
                    f(true);
                    break;
            }
        }
        return 1;
    }
}
