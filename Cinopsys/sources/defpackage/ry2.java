package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.perf.session.gauges.GaugeManager;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ry2 implements hgc {
    public final /* synthetic */ byte a;

    public /* synthetic */ ry2(byte b) {
        this.a = b;
    }

    @Override // defpackage.hgc
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                ak7 ak7Var = ExecutorsRegistrar.a;
                return new b04(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new dl3("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                ak7 ak7Var2 = ExecutorsRegistrar.a;
                return new b04(Executors.newCachedThreadPool(new dl3("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                ak7 ak7Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new dl3("Firebase Scheduler", 0, null));
            case 5:
                return Executors.newSingleThreadScheduledExecutor();
            case 6:
                return GaugeManager.lambda$new$0();
            case 7:
                return GaugeManager.lambda$new$1();
            case 8:
            default:
                return null;
        }
    }
}
