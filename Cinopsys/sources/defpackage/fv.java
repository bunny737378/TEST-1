package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class fv implements f56 {
    public static boolean f = true;
    public final gt a;
    public final Object b = new Object();
    public ozi c;
    public boolean d;
    public final dv e;

    public fv(gt gtVar) {
        this.a = gtVar;
        dv dvVar = new dv();
        this.e = dvVar;
        if (gtVar.isAttachedToWindow()) {
            Context context = gtVar.getContext();
            if (!this.d) {
                context.getApplicationContext().registerComponentCallbacks(dvVar);
                this.d = true;
            }
        }
        gtVar.addOnAttachStateChangeListener(new ev(this, (byte) 0));
    }

    @Override // defpackage.f56
    public final void a(j56 j56Var) {
        synchronized (this.b) {
            if (!j56Var.s) {
                j56Var.s = true;
                j56Var.b();
            }
        }
    }

    @Override // defpackage.f56
    public final j56 b() {
        l56 r56Var;
        l56 o56Var;
        j56 j56Var;
        synchronized (this.b) {
            gt gtVar = this.a;
            if (Build.VERSION.SDK_INT >= 29) {
                es.e(gtVar);
                o56Var = new o56();
            } else {
                if (f) {
                    try {
                        r56Var = new n56(this.a);
                    } catch (Throwable unused) {
                        f = false;
                        gt gtVar2 = this.a;
                        ozi oziVar = this.c;
                        if (oziVar == null) {
                            ozi oziVar2 = new ozi(gtVar2.getContext());
                            gtVar2.addView(oziVar2, -1);
                            this.c = oziVar2;
                            oziVar = oziVar2;
                        }
                        r56Var = new r56(oziVar);
                    }
                } else {
                    gt gtVar3 = this.a;
                    ozi oziVar3 = this.c;
                    if (oziVar3 == null) {
                        ozi oziVar4 = new ozi(gtVar3.getContext());
                        gtVar3.addView(oziVar4, -1);
                        this.c = oziVar4;
                        oziVar3 = oziVar4;
                    }
                    r56Var = new r56(oziVar3);
                }
                o56Var = r56Var;
            }
            j56Var = new j56(o56Var);
        }
        return j56Var;
    }
}
