package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.inputmethod.InputConnection;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class or4 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ or4(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.gt5
    public final Object j(Object obj) throws IOException {
        Object value;
        boolean zD;
        boolean zC;
        xk7 xk7Var;
        lo7 lo7VarG;
        lo7 lo7VarG2;
        yo7 yo7Var;
        byte b = this.q;
        float f = 0.0f;
        byte b2 = 2;
        byte b3 = 0;
        int i = 0;
        xk7 xk7Var2 = null;
        yo7 yo7Var2 = null;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                long j = ((a57) obj).a;
                int i2 = (int) (j >> 32);
                ((d24) obj2).j(Integer.valueOf((int) (j & 4294967295L)));
                Integer num = 0;
                return new a57((((long) i2) << 32) | (((long) num.intValue()) & 4294967295L));
            case 1:
                a57 a57Var = (a57) obj;
                ((d24) obj2).j(Integer.valueOf((int) (a57Var.a >> 32)));
                Integer num2 = 0;
                return new a57((((long) num2.intValue()) << 32) | (((long) ((int) (a57Var.a & 4294967295L))) & 4294967295L));
            case 2:
                os4 os4Var = (os4) obj2;
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                xcdVar.c(((Number) os4Var.I.d()).floatValue());
                xcdVar.D(xcdVar.K.b() * 12.0f * (1.0f - ((Number) os4Var.I.d()).floatValue()));
                return woiVar;
            case 3:
                tx4 tx4Var = (tx4) obj;
                n5g n5gVar = ((fx4) obj2).k;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, ix4.a((ix4) value, null, null, null, false, null, false, false, false, null, false, null, false, tx4Var, 4095)));
                return woiVar;
            case 4:
                hx4 hx4Var = (hx4) obj;
                return hx4.a(hx4Var, null, 0, null, hx4Var.h.i(Integer.valueOf(((tx4) obj2).c), Boolean.FALSE), null, null, null, 32639);
            case 5:
                b9e b9eVar = (b9e) obj;
                b9eVar.getClass();
                ((os) obj2).j(new hgi(b9eVar, new fw4(b2)));
                return woiVar;
            case 6:
                lqd lqdVar = (lqd) obj2;
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                ei7Var.a();
                if (ei7Var.getLayoutDirection() == eh7.q) {
                    zD = lqdVar.c();
                    zC = lqdVar.d();
                } else {
                    zD = lqdVar.d();
                    zC = lqdVar.c();
                }
                if (zD || zC) {
                    float fY0 = ei7Var.y0(24.0f) / Float.intBitsToFloat((int) (ei7Var.q.i() >> 32));
                    float f2 = fY0 <= 0.5f ? fY0 : 0.5f;
                    long j2 = -72057594037927936L;
                    ph4.U0(ei7Var, pp6.q(new k3b[]{new k3b(Float.valueOf(0.0f), new wl2(zD ? 0L : -72057594037927936L)), new k3b(Float.valueOf(f2), new wl2(j2)), new k3b(Float.valueOf(1.0f - f2), new wl2(j2)), new k3b(Float.valueOf(1.0f), new wl2(zC ? 0L : -72057594037927936L))}), 0L, 0L, 0.0f, null, 6, 62);
                }
                return woiVar;
            case 7:
                e75 e75Var = (e75) obj;
                e75Var.getClass();
                ((gt5) ((fu5) obj2)).j(new d55(e75Var));
                return woiVar;
            case 8:
                return f75.a((f75) obj, null, false, gk7.L((Exception) obj2), false, false, 25);
            case 9:
                dh7 dh7Var = (dh7) obj;
                dh7Var.getClass();
                ((x95) obj2).e = i53.t(dh7Var).W(dh7Var, true).d();
                return woiVar;
            case 10:
                h4a h4aVar = (h4a) obj2;
                Object[] objArr = h4aVar.q;
                int i3 = h4aVar.u;
                while (b3 < i3) {
                    ((xa9) objArr[b3]).d();
                    b3++;
                }
                return woiVar;
            case 11:
                um5 um5Var = (um5) obj;
                um5Var.getClass();
                ((zm5) obj2).e(um5Var, um5Var.q);
                return woiVar;
            case 12:
                xg1 xg1Var = (xg1) obj;
                xg1Var.getClass();
                x23 x23Var = new x23(new AtomicBoolean(false), (gc) obj2);
                if (xg1.j(new nsk(xg1Var, x23Var, b3), 30000L, new zwk((Object) xg1Var, (Object) x23Var, (byte) 14), xg1Var.k(), xg1Var.i()) == null) {
                    ih1 ih1VarN = xg1Var.n();
                    xg1Var.u(25, 13, ih1VarN);
                    x23Var.d(ih1VarN, null);
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                q16 q16Var = (q16) obj;
                q16Var.getClass();
                q16Var.i(w16.j);
                ((w16) obj2).c(q16Var, 0.55f, 0.45f);
                return woiVar;
            case 14:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.w(l8eVar, ((Boolean) obj2).booleanValue() ? poh.q : poh.t);
                return woiVar;
            case 15:
                j1d j1dVar = (j1d) obj2;
                if (!((il6) obj).I) {
                    return thi.q;
                }
                j1dVar.q = false;
                return thi.u;
            case 16:
                ((p4g) obj2).l(null);
                return woiVar;
            case 17:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7.v0(mn7Var, 4, null, new cz2(1855481595, true, new ue2((dw6) obj2, b2)), 6);
                return woiVar;
            case 18:
                ahk ahkVar = (ahk) obj2;
                ((Context) obj).getClass();
                return ahkVar;
            case 19:
                k27 k27Var = (k27) obj2;
                dka dkaVar = (dka) obj;
                InputConnection inputConnection = dkaVar.b;
                if (inputConnection != null) {
                    inputConnection.closeConnection();
                    dkaVar.b = null;
                }
                h4a h4aVar2 = k27Var.d;
                Object[] objArr2 = h4aVar2.q;
                int i4 = h4aVar2.u;
                while (true) {
                    if (i >= i4) {
                        i = -1;
                    } else if (!e77.i((j8j) objArr2[i], dkaVar)) {
                        i++;
                    }
                }
                if (i >= 0) {
                    h4aVar2.m(i);
                }
                if (h4aVar2.u == 0) {
                    k27Var.b.b();
                }
                return woiVar;
            case 20:
                ml7 ml7Var = (ml7) obj2;
                zj7 zj7Var = ml7Var.n;
                boolean z = ml7Var.h;
                float f3 = -((Float) obj).floatValue();
                if ((f3 >= 0.0f || ml7Var.d()) && (f3 <= 0.0f || ml7Var.c())) {
                    if (Math.abs(ml7Var.f) > 0.5f) {
                        m17.c("entered drag with non-zero pending scroll");
                    }
                    float f4 = ml7Var.f + f3;
                    ml7Var.f = f4;
                    if (Math.abs(f4) > 0.5f) {
                        float f5 = ml7Var.f;
                        int iR = ul8.R(f5);
                        xk7 xk7VarH = ((xk7) ml7Var.d.getValue()).h(iR, !ml7Var.a);
                        if (xk7VarH == null || (xk7Var = ml7Var.b) == null) {
                            xk7Var2 = xk7VarH;
                        } else {
                            xk7 xk7VarH2 = xk7Var.h(iR, true);
                            if (xk7VarH2 != null) {
                                ml7Var.b = xk7VarH2;
                                xk7Var2 = xk7VarH;
                            }
                        }
                        if (xk7Var2 != null) {
                            ml7Var.g(xk7Var2, ml7Var.a, true);
                            nal.x(ml7Var.p);
                            float f6 = f5 - ml7Var.f;
                            cl7 cl7VarI = ml7Var.i();
                            if (cl7VarI != null && z) {
                                cl7VarI.g((bl7) zj7Var.getValue(), f6, xk7Var2);
                            }
                        } else {
                            ci7 ci7Var = ml7Var.i;
                            if (ci7Var != null) {
                                ci7Var.l();
                            }
                            float f7 = f5 - ml7Var.f;
                            xk7 xk7VarH3 = ml7Var.h();
                            cl7 cl7VarI2 = ml7Var.i();
                            if (cl7VarI2 != null && z) {
                                cl7VarI2.g((bl7) zj7Var.getValue(), f7, xk7VarH3);
                            }
                        }
                    }
                    if (Math.abs(ml7Var.f) > 0.5f) {
                        f3 -= ml7Var.f;
                        ml7Var.f = 0.0f;
                    }
                    f = f3;
                }
                break;
            case 21:
                un7 un7Var = (un7) obj2;
                return un7Var.a0(((Integer) obj).intValue(), un7Var.v);
            case 22:
                bgd bgdVar = (bgd) obj2;
                ((Integer) obj).getClass();
                return bgdVar;
            case 23:
                fp7 fp7Var = (fp7) obj2;
                float f8 = -((Float) obj).floatValue();
                boolean z2 = fp7Var.m;
                f4b f4bVar = fp7Var.d;
                if ((f8 >= 0.0f || fp7Var.d()) && (f8 <= 0.0f || fp7Var.c())) {
                    if (Math.abs(fp7Var.o) > 0.5f) {
                        m17.c("entered drag with non-zero pending scroll");
                    }
                    fp7Var.k = true;
                    float f9 = fp7Var.o + f8;
                    fp7Var.o = f9;
                    if (Math.abs(f9) > 0.5f) {
                        float f10 = fp7Var.o;
                        int iR2 = ul8.R(f10);
                        yo7 yo7VarH = ((yo7) f4bVar.getValue()).h(iR2, !fp7Var.a);
                        if (yo7VarH == null || (yo7Var = fp7Var.b) == null) {
                            yo7Var2 = yo7VarH;
                        } else {
                            yo7 yo7VarH2 = yo7Var.h(iR2, true);
                            if (yo7VarH2 != null) {
                                fp7Var.b = yo7VarH2;
                                yo7Var2 = yo7VarH;
                            }
                        }
                        if (yo7Var2 != null) {
                            fp7Var.f(yo7Var2, fp7Var.a, true);
                            nal.x(fp7Var.s);
                            if (z2 && (lo7VarG2 = fp7Var.g()) != null) {
                                float f11 = f10 - fp7Var.o;
                                qv4 qv4Var = lo7VarG2.b;
                                qv4Var.v = yo7Var2;
                                lo7VarG2.a.j(qv4Var, f11);
                            }
                        } else {
                            ci7 ci7Var2 = fp7Var.g;
                            if (ci7Var2 != null) {
                                ci7Var2.l();
                            }
                            if (z2 && (lo7VarG = fp7Var.g()) != null) {
                                float f12 = f10 - fp7Var.o;
                                yo7 yo7Var3 = (yo7) f4bVar.getValue();
                                qv4 qv4Var2 = lo7VarG.b;
                                qv4Var2.v = yo7Var3;
                                lo7VarG.a.j(qv4Var2, f12);
                            }
                        }
                    }
                    if (Math.abs(fp7Var.o) > 0.5f) {
                        f8 -= fp7Var.o;
                        fp7Var.o = 0.0f;
                    }
                    f = f8;
                }
                break;
            case 24:
                qgk qgkVar = (qgk) obj;
                qgkVar.getClass();
                ((wgk) qgkVar).a((b4) obj2);
                return woiVar;
            case 25:
                ((nu7) obj2).j(Float.valueOf(Float.intBitsToFloat((int) (((rma) obj).a >> 32))));
                return woiVar;
            case 26:
                byte[] bArr = (byte[]) obj2;
                File file = (File) obj;
                file.getClass();
                if (bArr.length == 0) {
                    w46.k("empty avatar bytes");
                    return null;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(bArr);
                    fileOutputStream.close();
                    return woiVar;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        nal.g(fileOutputStream, th);
                        throw th2;
                    }
                }
            case 27:
                Bitmap bitmap = (Bitmap) obj2;
                File file2 = (File) obj;
                file2.getClass();
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2)) {
                        throw new IOException("png encode failed");
                    }
                    fileOutputStream2.close();
                    return woiVar;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        nal.g(fileOutputStream2, th3);
                        throw th4;
                    }
                }
            case 28:
                return ((nl8) obj2).d(((Integer) obj).intValue());
            default:
                bsc bscVar = (bsc) obj;
                bscVar.getClass();
                ((qz8) obj2).getClass();
                int iOrdinal = bscVar.ordinal();
                if (iOrdinal == 0) {
                    return "movie";
                }
                if (iOrdinal == 1) {
                    return "show";
                }
                if (iOrdinal == 2) {
                    return "season";
                }
                if (iOrdinal == 3) {
                    return "episode";
                }
                qp3.c();
                return null;
        }
        return Float.valueOf(-f);
    }
}
