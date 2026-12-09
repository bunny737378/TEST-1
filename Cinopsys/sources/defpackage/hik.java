package defpackage;

import android.app.ActivityManager;
import android.os.Process;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hik implements Runnable {
    public static final /* synthetic */ hik t = new hik((byte) 0);
    public static final /* synthetic */ hik u = new hik((byte) 3);
    public final /* synthetic */ byte q;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        switch (this.q) {
            case 0:
            case 1:
            case 2:
            case 3:
                break;
            default:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                try {
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    int i = runningAppProcessInfo.importance;
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 17);
                    sb.append("Memory state is: ");
                    sb.append(i);
                    Log.i("PhenotypeProcessReaper", sb.toString());
                    z = runningAppProcessInfo.importance >= 400;
                } catch (RuntimeException e) {
                    Log.w("PhenotypeProcessReaper", "Failed to retrieve memory state, not killing process.", e);
                }
                if (new Boolean(z).booleanValue()) {
                    Log.i("PhenotypeProcessReaper", "Killing process to refresh experiment configuration");
                    Process.killProcess(Process.myPid());
                    System.exit(0);
                }
                break;
        }
    }

    public /* synthetic */ hik(byte b) {
        this.q = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final /* synthetic */ void d() {
    }
}
