package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Build;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class ux implements ComponentCallbacks2 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ ux(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        switch (this.q) {
            case 0:
                vx vxVar = (vx) this.t;
                synchronized (vxVar) {
                    if (((bzc) ((WeakReference) vxVar.b).get()) == null) {
                        vxVar.f();
                    }
                    break;
                }
                return;
            default:
                configuration.getClass();
                return;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        switch (this.q) {
            case 0:
                onTrimMemory(80);
                break;
            default:
                ((b0) this.t).j(gji.w);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        fzc fzcVarC;
        long jC;
        switch (this.q) {
            case 0:
                vx vxVar = (vx) this.t;
                synchronized (vxVar) {
                    bzc bzcVar = (bzc) ((WeakReference) vxVar.b).get();
                    if (bzcVar != null) {
                        yyc yycVar = bzcVar.a;
                        if (i >= 40) {
                            fzc fzcVarC2 = bzcVar.c();
                            if (fzcVarC2 != null) {
                                fzcVarC2.a();
                            }
                        } else if (i >= 20) {
                            ((tx) vxVar.c).a(yycVar.a);
                        } else if (i >= 10 && (fzcVarC = bzcVar.c()) != null) {
                            synchronized (fzcVarC.c) {
                                jC = fzcVarC.a.c.c();
                            }
                            long j = jC / 2;
                            synchronized (fzcVarC.c) {
                                fzcVarC.a.c.m(j);
                            }
                        }
                    } else {
                        vxVar.f();
                    }
                }
                return;
            default:
                gji gjiVar = gji.t;
                gji gjiVar2 = gji.u;
                gji gjiVar3 = gji.w;
                gji gjiVar4 = gji.v;
                b0 b0Var = (b0) this.t;
                int i2 = Build.VERSION.SDK_INT;
                if (i >= 80) {
                    gjiVar = gjiVar3;
                } else if (i >= 60) {
                    gjiVar = gjiVar4;
                } else if (i >= 40) {
                    if (i2 >= 34) {
                        gjiVar = gjiVar4;
                    } else {
                        gjiVar = gjiVar2;
                    }
                } else if (i < 20) {
                    if (i >= 15) {
                        gjiVar = gjiVar3;
                    } else if (i >= 10) {
                        gjiVar = gjiVar4;
                    } else if (i >= 5) {
                        gjiVar = gjiVar2;
                    }
                }
                b0Var.j(gjiVar);
                return;
        }
    }
}
