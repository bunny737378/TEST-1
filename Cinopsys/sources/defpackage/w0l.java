package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class w0l implements Runnable {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ long t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ bzk x;

    public w0l(i1l i1lVar, Bundle bundle, v0l v0lVar, v0l v0lVar2, long j) {
        this.u = bundle;
        this.v = v0lVar;
        this.w = v0lVar2;
        this.t = j;
        Objects.requireNonNull(i1lVar);
        this.x = i1lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h0l h0lVarA0;
        byte b = this.q;
        Object obj = this.v;
        Object obj2 = this.u;
        bzk bzkVar = this.x;
        switch (b) {
            case 0:
                i1l i1lVar = (i1l) bzkVar;
                Bundle bundle = (Bundle) obj2;
                v0l v0lVar = (v0l) obj;
                v0l v0lVar2 = (v0l) this.w;
                i1lVar.getClass();
                bundle.remove("screen_name");
                bundle.remove("screen_class");
                f4l f4lVar = (f4l) i1lVar.q;
                zrk zrkVar = f4lVar.v;
                u8l u8lVar = f4lVar.E;
                x0l x0lVar = z0l.S0;
                if (zrkVar.j0(null, x0lVar)) {
                    f4l.l(u8lVar);
                    h0lVarA0 = u8lVar.A0();
                } else {
                    h0lVarA0 = h0l.s;
                }
                h0l h0lVar = h0lVarA0;
                gcl gclVar = f4lVar.A;
                f4l.k(gclVar);
                Bundle bundleM0 = gclVar.m0(null, "screen_view", bundle, null, false, h0lVar);
                if (f4lVar.v.j0(null, x0lVar)) {
                    f4l.l(u8lVar);
                    u8lVar.A0().l();
                }
                i1lVar.h0(v0lVar, v0lVar2, this.t, true, bundleM0);
                break;
            default:
                Object obj3 = this.w;
                ((u8l) bzkVar).o0(this.t, obj3, (String) obj2, (String) obj);
                break;
        }
    }

    public w0l(u8l u8lVar, String str, String str2, Object obj, long j) {
        this.u = str;
        this.v = str2;
        this.w = obj;
        this.t = j;
        this.x = u8lVar;
    }
}
