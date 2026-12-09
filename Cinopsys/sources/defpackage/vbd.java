package defpackage;

import android.graphics.RenderEffect;
import android.util.Log;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vbd implements pe4, ka3, q2g, vfg, shi, vw2 {
    public final /* synthetic */ byte q;

    public static /* bridge */ /* synthetic */ RenderEffect e(Object obj) {
        return (RenderEffect) obj;
    }

    public static /* synthetic */ void i() {
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void j(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void k(long j) {
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + j);
    }

    public static /* synthetic */ void l(Object obj, Object obj2, String str) {
        throw new at3(str + obj + obj2, (byte) 1);
    }

    public static /* synthetic */ void m(String str) {
        throw new NoSuchElementException(str);
    }

    public static /* synthetic */ void n(String str, Object obj) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void o(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void p(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    public static /* synthetic */ void q() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void r(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void s(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void t(String str, Object obj) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void u() throws uok {
        throw new uok();
    }

    public static /* synthetic */ void v(String str) throws vok {
        throw new vok(str);
    }

    public static /* synthetic */ void w(String str, Object obj) {
        throw new IllegalArgumentException((str + obj).toString());
    }

    @Override // defpackage.q2g
    public final boolean a() {
        return false;
    }

    public final ArrayList d(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((adk) it.next()).a());
        }
        return arrayList;
    }

    @Override // defpackage.vw2
    public final Object g(v70 v70Var) {
        switch (this.q) {
            case 15:
                return TransportRegistrar.lambda$getComponents$0(v70Var);
            case 16:
                return TransportRegistrar.lambda$getComponents$1(v70Var);
            default:
                return TransportRegistrar.lambda$getComponents$2(v70Var);
        }
    }

    @Override // defpackage.vfg
    public final Object get() {
        throw new IllegalStateException();
    }

    @Override // defpackage.ka3
    public final Object h(nfl nflVar) {
        boolean z;
        if (nflVar.j()) {
            ro0 ro0Var = (ro0) nflVar.h();
            xe8 xe8Var = xe8.R;
            xe8Var.w("Crashlytics report successfully enqueued to DataTransport: " + ro0Var.b);
            File file = ro0Var.c;
            if (file.delete()) {
                xe8Var.w("Deleted report file: " + file.getPath());
            } else {
                xe8Var.F(null, "Crashlytics could not delete report file: " + file.getPath());
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", nflVar.g());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ vbd(byte b) {
        this.q = b;
    }

    @Override // defpackage.shi
    public final void b(Exception exc) {
    }

    @Override // defpackage.pe4
    public final double c(double d) {
        return d;
    }
}
