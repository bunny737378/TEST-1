package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class pn5 implements ho4 {
    public final Context q;
    public final on5 t;
    public final Object u = new Object();
    public Handler v;
    public ThreadPoolExecutor w;
    public ThreadPoolExecutor x;
    public yy1 y;

    public pn5(Context context, on5 on5Var) {
        bn1.p("Context cannot be null", context);
        this.q = context.getApplicationContext();
        this.t = on5Var;
    }

    @Override // defpackage.ho4
    public final void a(yy1 yy1Var) {
        synchronized (this.u) {
            this.y = yy1Var;
        }
        synchronized (this.u) {
            if (this.y == null) {
                return;
            }
            ThreadPoolExecutor threadPoolExecutor = this.w;
            if (threadPoolExecutor == null) {
                ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new e23("emojiCompat"));
                threadPoolExecutor2.allowCoreThreadTimeOut(true);
                this.x = threadPoolExecutor2;
                this.w = threadPoolExecutor2;
                threadPoolExecutor = threadPoolExecutor2;
            }
            threadPoolExecutor.execute(new n0(this, (byte) 6));
        }
    }

    public final void b() {
        synchronized (this.u) {
            this.y = null;
            Handler handler = this.v;
            if (handler != null) {
                handler.removeCallbacks(null);
            }
            this.v = null;
            ThreadPoolExecutor threadPoolExecutor = this.x;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.shutdown();
            }
            this.w = null;
            this.x = null;
        }
    }

    public final to5 c() {
        try {
            Context context = this.q;
            Object[] objArr = {this.t};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            b13 b13VarA = nn5.a(context, Collections.unmodifiableList(arrayList));
            boolean z = b13VarA.a;
            if (z) {
                throw new RuntimeException(tb2.k(z ? 1 : 0, "fetchFonts failed (", ")"));
            }
            to5[] to5VarArr = (to5[]) ((List) b13VarA.b).get(0);
            if (to5VarArr == null || to5VarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return to5VarArr[0];
        } catch (PackageManager.NameNotFoundException e) {
            fn2.h("provider not found", e);
            return null;
        }
    }
}
