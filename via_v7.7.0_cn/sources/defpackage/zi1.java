package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public class zi1 implements kr3 {
    public final Context a;
    public final ax0 b;
    public final SchedulerConfig c;

    public zi1(Context context, ax0 ax0Var, SchedulerConfig schedulerConfig) {
        this.a = context;
        this.b = ax0Var;
        this.c = schedulerConfig;
    }

    @Override // defpackage.kr3
    public void a(kg3 kg3Var, int i) {
        b(kg3Var, i, false);
    }

    @Override // defpackage.kr3
    public void b(kg3 kg3Var, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.a.getSystemService("jobscheduler");
        int iC = c(kg3Var);
        if (!z && d(jobScheduler, iC, i)) {
            op1.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", kg3Var);
            return;
        }
        long jF = this.b.F(kg3Var);
        JobInfo.Builder builderC = this.c.c(new JobInfo.Builder(iC, componentName), kg3Var.d(), jF, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", kg3Var.b());
        persistableBundle.putInt("priority", v82.a(kg3Var.d()));
        if (kg3Var.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(kg3Var.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        op1.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", kg3Var, Integer.valueOf(iC), Long.valueOf(this.c.g(kg3Var.d(), jF, i)), Long.valueOf(jF), Integer.valueOf(i));
        jobScheduler.schedule(builderC.build());
    }

    public int c(kg3 kg3Var) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(kg3Var.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(v82.a(kg3Var.d())).array());
        if (kg3Var.c() != null) {
            adler32.update(kg3Var.c());
        }
        return (int) adler32.getValue();
    }

    public final boolean d(JobScheduler jobScheduler, int i, int i2) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i3 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i) {
                if (i3 >= i2) {
                    return true;
                }
            }
        }
        return false;
    }
}
