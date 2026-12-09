package defpackage;

import android.content.Context;
import android.os.StrictMode;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class xdl {
    public static final n14 h = new n14((byte) 1);
    public static final ldl i;
    public volatile vx a;
    public final zal b;
    public final String c;
    public final boolean d;
    public final j2d e;
    public final uk0 f;
    public final fsc g;

    static {
        aqk aqkVar = aqk.c;
        int i2 = rx6.u;
        i = new ldl(aqkVar, false, j2d.B);
    }

    public xdl(zal zalVar, ldl ldlVar) {
        this.b = zalVar;
        Context context = zalVar.b;
        String str = ldlVar.d;
        if (str == null) {
            str = (String) ldlVar.a.apply(context);
            ldlVar.d = str;
        }
        this.c = str;
        this.d = ldlVar.b;
        this.e = ldlVar.c;
        this.a = null;
        this.f = new uk0((byte) 1);
        this.g = new fsc(zalVar, str);
    }

    public final vx a() {
        vx vxVar;
        vx vxVar2 = this.a;
        if (vxVar2 != null) {
            return vxVar2;
        }
        synchronized (this) {
            vxVar = this.a;
            if (vxVar == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                try {
                    vx vxVarV = this.g.v();
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    int i2 = ((oel) vxVarV.e).c - 2;
                    if (i2 == 15 || i2 == 16) {
                        vxVar = vxVarV;
                    } else {
                        zal zalVar = this.b;
                        zalVar.f.a();
                        if (((oel) vxVarV.e).a && ((String) vxVarV.b).isEmpty()) {
                            final byte b = 0;
                            zalVar.a().execute(new Runnable(this) { // from class: ndl
                                public final /* synthetic */ xdl t;

                                {
                                    this.t = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    bj5 bj5VarA;
                                    byte b2 = b;
                                    xdl xdlVar = this.t;
                                    switch (b2) {
                                        case 0:
                                            xdlVar.b();
                                            return;
                                        default:
                                            final hel helVar = xdlVar.b.h;
                                            boolean z = xdlVar.d;
                                            pdl pdlVar = pdl.a;
                                            final lel lelVar = (lel) helVar.c.get();
                                            if (lelVar == null && !z) {
                                                yw6 yw6Var = yw6.t;
                                                return;
                                            }
                                            if ((helVar.e & 64) == 0) {
                                                CopyOnWriteArrayList copyOnWriteArrayList = helVar.f;
                                                synchronized (copyOnWriteArrayList) {
                                                    int i3 = helVar.e;
                                                    if ((i3 & 64) == 0) {
                                                        copyOnWriteArrayList.add(pdlVar);
                                                        helVar.e = i3 | 64;
                                                    }
                                                    break;
                                                }
                                            }
                                            if (helVar.h == null) {
                                                synchronized (helVar.g) {
                                                    if (helVar.h == null) {
                                                        if (lelVar == null) {
                                                            lelVar = gel.a;
                                                        }
                                                        Context context = helVar.a;
                                                        if (nal.P(context)) {
                                                            bj5VarA = ((hcl) helVar.d.get()).a(new fjk(helVar, lelVar, false));
                                                            helVar.h = bj5VarA;
                                                        } else {
                                                            hik hikVar = hik.u;
                                                            vfg vfgVar = helVar.b;
                                                            bj5VarA = v3.s(nal.M(context, Executors.callable(hikVar, null), (Executor) vfgVar.get()), new zi0() { // from class: fel
                                                                @Override // defpackage.zi0
                                                                public final h78 apply(Object obj) {
                                                                    hel helVar2 = helVar;
                                                                    return ((hcl) helVar2.d.get()).a(new fjk(helVar2, lelVar, false));
                                                                }
                                                            }, (Executor) vfgVar.get());
                                                            helVar.h = bj5VarA;
                                                        }
                                                        bj5VarA.a(new m70((Object) bj5VarA, (byte) 27), (Executor) helVar.b.get());
                                                    }
                                                    break;
                                                }
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            vxVar = new vx(qel.B(), (oel) vxVarV.e);
                        } else {
                            zalVar.a().execute(new dt(this, (byte) 7));
                            zalVar.a.x((onk) vxVarV.c, this.e, this.c);
                            afl aflVar = ((zal) this.g.t).f;
                            hnk hnkVar = hnk.w;
                            ucl uclVarD = aflVar.d();
                            if (uclVarD.v() && uclVarD.A().contains(hnkVar) && !uclVarD.G()) {
                                final byte b2 = 1;
                                zalVar.a().execute(new Runnable(this) { // from class: ndl
                                    public final /* synthetic */ xdl t;

                                    {
                                        this.t = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        bj5 bj5VarA;
                                        byte b3 = b2;
                                        xdl xdlVar = this.t;
                                        switch (b3) {
                                            case 0:
                                                xdlVar.b();
                                                return;
                                            default:
                                                final hel helVar = xdlVar.b.h;
                                                boolean z = xdlVar.d;
                                                pdl pdlVar = pdl.a;
                                                final lel lelVar = (lel) helVar.c.get();
                                                if (lelVar == null && !z) {
                                                    yw6 yw6Var = yw6.t;
                                                    return;
                                                }
                                                if ((helVar.e & 64) == 0) {
                                                    CopyOnWriteArrayList copyOnWriteArrayList = helVar.f;
                                                    synchronized (copyOnWriteArrayList) {
                                                        int i3 = helVar.e;
                                                        if ((i3 & 64) == 0) {
                                                            copyOnWriteArrayList.add(pdlVar);
                                                            helVar.e = i3 | 64;
                                                        }
                                                        break;
                                                    }
                                                }
                                                if (helVar.h == null) {
                                                    synchronized (helVar.g) {
                                                        if (helVar.h == null) {
                                                            if (lelVar == null) {
                                                                lelVar = gel.a;
                                                            }
                                                            Context context = helVar.a;
                                                            if (nal.P(context)) {
                                                                bj5VarA = ((hcl) helVar.d.get()).a(new fjk(helVar, lelVar, false));
                                                                helVar.h = bj5VarA;
                                                            } else {
                                                                hik hikVar = hik.u;
                                                                vfg vfgVar = helVar.b;
                                                                bj5VarA = v3.s(nal.M(context, Executors.callable(hikVar, null), (Executor) vfgVar.get()), new zi0() { // from class: fel
                                                                    @Override // defpackage.zi0
                                                                    public final h78 apply(Object obj) {
                                                                        hel helVar2 = helVar;
                                                                        return ((hcl) helVar2.d.get()).a(new fjk(helVar2, lelVar, false));
                                                                    }
                                                                }, (Executor) vfgVar.get());
                                                                helVar.h = bj5VarA;
                                                            }
                                                            bj5VarA.a(new m70((Object) bj5VarA, (byte) 27), (Executor) helVar.b.get());
                                                        }
                                                        break;
                                                    }
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                            }
                            vxVar = vxVarV;
                        }
                    }
                    if (!this.d || ((oel) vxVar.e).c != 17) {
                        this.a = vxVar;
                    }
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            }
        }
        return vxVar;
    }

    public final void b() {
        fsc fscVar = this.g;
        zal zalVar = (zal) fscVar.t;
        hcl hclVar = (hcl) zalVar.d.get();
        String str = (String) fscVar.v;
        hclVar.getClass();
        str.getClass();
        y9l y9lVar = hclVar.a;
        iyg iygVarB = iyg.b();
        iygVarB.d = new zdl(str, (byte) 5);
        iyg iygVarA = iygVarB.a();
        byte b = 0;
        u3 u3VarR = v3.r(hcl.b(y9lVar.b(0, iygVarA).e(x74.q, new j7k())), nel.b, zalVar.a());
        wdl wdlVar = new wdl(fscVar, b);
        zal zalVar2 = this.b;
        v3.s(u3VarR, wdlVar, zalVar2.a()).a(new qdl(this, u3VarR, b), zalVar2.a());
    }
}
