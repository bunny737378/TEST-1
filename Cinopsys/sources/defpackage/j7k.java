package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import android.util.Log;
import com.cinopsys.movieshows.CinopsysApp;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class j7k implements aod, c3d, ka3, jel {
    public static final /* synthetic */ j7k q = new j7k();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ea0 ea0Var, String str, la3 la3Var) {
        e8k e8kVar;
        a3g a3gVar;
        if (la3Var instanceof e8k) {
            e8kVar = (e8k) la3Var;
            int i = e8kVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                e8kVar.y = i - Integer.MIN_VALUE;
            } else {
                e8kVar = new e8k(this, la3Var);
            }
        } else {
            e8kVar = new e8k(this, la3Var);
        }
        Object objV = e8kVar.w;
        int i2 = e8kVar.y;
        try {
            if (i2 == 0) {
                d26.N(objV);
                xrb xrbVar = ((i3g) ea0Var.a.X.getValue()).b;
                e8kVar.v = str;
                e8kVar.y = 1;
                objV = bf3.v(xrbVar, e8kVar);
                jc3 jc3Var = jc3.q;
                if (objV == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = e8kVar.v;
                d26.N(objV);
            }
            a3gVar = (a3g) objV;
        } catch (Exception e) {
            Log.w(str, "Spoiler prefs read failed; falling back to defaults", e);
            a3gVar = a3g.f;
        }
        return new f8k(a3gVar.a, a3gVar.e, a3gVar.d);
    }

    @Override // defpackage.c3d
    public final /* synthetic */ void accept(Object obj, Object obj2) {
        int i = y9l.k;
    }

    @Override // defpackage.aod
    public final wv7 b(int i, int i2, CharSequence charSequence) {
        char cCharAt;
        int i3 = i + 4;
        if (i3 >= charSequence.length() || charSequence.charAt(i + 1) != 'w' || charSequence.charAt(i + 2) != 'w' || charSequence.charAt(i + 3) != '.') {
            return null;
        }
        if (i != i2 && ((cCharAt = charSequence.charAt(i - 1)) == '.' || ((cCharAt >= 'A' && cCharAt <= 'Z') || ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= '0' && cCharAt <= '9'))))) {
            i = -1;
        }
        if (i == -1) {
            return null;
        }
        int iZ = aab.Z(charSequence, i3);
        if (iZ != -1) {
            int i4 = iZ;
            while (true) {
                i4--;
                if (i4 <= i3) {
                    break;
                }
                if (charSequence.charAt(i4) != '.' || i4 <= i3) {
                }
            }
            iZ = -1;
        } else {
            iZ = -1;
        }
        if (iZ != -1) {
            return new wv7(yv7.u, i, iZ + 1);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0123  */
    /* JADX WARN: Code duplicated, block: B:28:0x0148 A[PHI: r1 r3 r7 r8 r9
      0x0148: PHI (r1v22 java.lang.Object) = (r1v21 java.lang.Object), (r1v1 java.lang.Object) binds: [B:27:0x0146, B:18:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x0148: PHI (r3v10 wv0) = (r3v7 wv0), (r3v11 wv0) binds: [B:27:0x0146, B:18:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x0148: PHI (r7v7 k8k) = (r7v4 k8k), (r7v9 k8k) binds: [B:27:0x0146, B:18:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x0148: PHI (r8v14 ea0) = (r8v11 ea0), (r8v16 ea0) binds: [B:27:0x0146, B:18:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x0148: PHI (r9v5 android.content.Context) = (r9v3 android.content.Context), (r9v6 android.content.Context) binds: [B:27:0x0146, B:18:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x015d  */
    /* JADX WARN: Code duplicated, block: B:33:0x018a  */
    /* JADX WARN: Code duplicated, block: B:36:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:40:0x0205  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(Context context, la3 la3Var) {
        h7k h7kVar;
        ea0 ea0VarD;
        Context context2;
        j8k j8kVar;
        k8k k8kVarA;
        Object objV;
        k8k k8kVar;
        ea0 ea0Var;
        Context context3;
        wv0 wv0Var;
        i4 i4Var;
        Object objD;
        ea0 ea0Var2;
        i4 i4Var2;
        Context context4;
        wv0 wv0Var2;
        k8k k8kVar2;
        Context context5;
        k8k k8kVar3;
        k8k k8kVar4;
        int iA;
        h7k h7kVar2;
        ym2 ym2VarD;
        Object objA;
        ym2 ym2Var;
        wv0 wv0Var3;
        Context context6;
        k8k k8kVar5;
        ea0 ea0Var3;
        f8k f8kVar;
        Object objL;
        f8k f8kVar2;
        ym2 ym2Var2;
        wv0 wv0Var4;
        Context context7;
        if (la3Var instanceof h7k) {
            h7kVar = (h7k) la3Var;
            int i = h7kVar.J;
            if ((i & Integer.MIN_VALUE) != 0) {
                h7kVar.J = i - Integer.MIN_VALUE;
            } else {
                h7kVar = new h7k(this, la3Var);
            }
        } else {
            h7kVar = new h7k(this, la3Var);
        }
        Object objV2 = h7kVar.H;
        int i2 = h7kVar.J;
        Object obj = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objV2);
                context.getClass();
                Object applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                ea0VarD = ((CinopsysApp) ((ga0) applicationContext)).d();
                oyc oycVar = ((l7h) ea0VarD.a.Z.getValue()).c;
                context2 = context;
                h7kVar.v = context2;
                h7kVar.w = ea0VarD;
                j8kVar = k8k.q;
                h7kVar.x = j8kVar;
                h7kVar.J = 1;
                objV2 = bf3.v(oycVar, h7kVar);
                if (objV2 != obj) {
                    j8kVar.getClass();
                    k8kVarA = j8k.a((q6h) objV2);
                    nsg nsgVar = ((zsg) ea0VarD.a.g.getValue()).f;
                    h7kVar.v = context2;
                    h7kVar.w = ea0VarD;
                    h7kVar.x = k8kVarA;
                    h7kVar.J = 2;
                    objV = bf3.v(nsgVar, h7kVar);
                    if (objV != obj) {
                        ea0 ea0Var4 = ea0VarD;
                        k8kVar = k8kVarA;
                        objV2 = objV;
                        ea0Var = ea0Var4;
                        context3 = context2;
                        wv0Var = (wv0) objV2;
                        oyc oycVar2 = ((l7h) ea0Var.a.Z.getValue()).d;
                        h7kVar.v = context3;
                        h7kVar.w = ea0Var;
                        h7kVar.x = k8kVar;
                        h7kVar.y = wv0Var;
                        h7kVar.J = 3;
                        objV2 = bf3.v(oycVar2, h7kVar);
                        if (objV2 != obj) {
                            i4Var = (i4) objV2;
                            h7kVar.v = context3;
                            h7kVar.w = ea0Var;
                            h7kVar.x = k8kVar;
                            h7kVar.y = wv0Var;
                            h7kVar.z = i4Var;
                            h7kVar.J = 4;
                            objD = d(context3, ea0Var, h7kVar);
                            if (objD != obj) {
                                ea0Var2 = ea0Var;
                                i4Var2 = i4Var;
                                objV2 = objD;
                                context4 = context3;
                                wv0Var2 = wv0Var;
                                k8kVar2 = k8kVar;
                                context5 = (Context) objV2;
                                nwf nwfVar = ((u7k) ea0Var2.a.c0.getValue()).b;
                                h7kVar.v = context4;
                                h7kVar.w = ea0Var2;
                                h7kVar.x = k8kVar2;
                                h7kVar.y = wv0Var2;
                                h7kVar.z = i4Var2;
                                h7kVar.A = context5;
                                h7kVar.B = k8kVar2;
                                h7kVar.C = k8kVar2;
                                h7kVar.J = 5;
                                objV2 = bf3.v(nwfVar, h7kVar);
                                if (objV2 != obj) {
                                    k8kVar3 = k8kVar2;
                                    k8kVar4 = k8kVar3;
                                    iA = k8kVar2.a(((Number) objV2).intValue());
                                    long jD = ((long) nsh.d(context4, wv0Var2, i4Var2, false)) << 32;
                                    int iD = nsh.d(context4, wv0Var2, i4Var2, true);
                                    h7kVar2 = h7kVar;
                                    ym2VarD = k8kVar4.d(jD, ((long) iD) << 32);
                                    h7kVar2.v = null;
                                    h7kVar2.w = ea0Var2;
                                    h7kVar2.x = null;
                                    h7kVar2.y = null;
                                    h7kVar2.z = null;
                                    h7kVar2.A = context5;
                                    h7kVar2.B = k8kVar3;
                                    h7kVar2.C = wv0Var2;
                                    h7kVar2.D = ym2VarD;
                                    h7kVar2.G = iA;
                                    h7kVar2.J = 6;
                                    objA = f8k.d.a(ea0Var2, "CinopsysWidget", h7kVar2);
                                    if (objA != obj) {
                                        ym2Var = ym2VarD;
                                        objV2 = objA;
                                        wv0Var3 = wv0Var2;
                                        context6 = context5;
                                        k8kVar5 = k8kVar3;
                                        ea0Var3 = ea0Var2;
                                        f8kVar = (f8k) objV2;
                                        jk3 jk3Var = (jk3) ea0Var3.g.b();
                                        wv0 wv0Var5 = ea0Var3.b;
                                        h7kVar2.v = null;
                                        h7kVar2.w = null;
                                        h7kVar2.x = null;
                                        h7kVar2.y = null;
                                        h7kVar2.z = null;
                                        h7kVar2.A = context6;
                                        h7kVar2.B = k8kVar5;
                                        h7kVar2.C = wv0Var3;
                                        h7kVar2.D = ym2Var;
                                        h7kVar2.E = f8kVar;
                                        h7kVar2.F = ea0Var3;
                                        h7kVar2.G = iA;
                                        h7kVar2.J = 7;
                                        objL = li3.c.l(jk3Var, wv0Var5, h7kVar2);
                                        if (objL != obj) {
                                            f8kVar2 = f8kVar;
                                            ym2Var2 = ym2Var;
                                            wv0Var4 = wv0Var3;
                                            objV2 = objL;
                                            context7 = context6;
                                            return new l7k(context7, k8kVar5, iA, wv0Var4, ym2Var2, f8kVar2, ea0Var3, (li3) objV2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return obj;
            case 1:
                j8k j8kVar2 = (j8k) h7kVar.x;
                ea0VarD = h7kVar.w;
                Context context8 = h7kVar.v;
                d26.N(objV2);
                j8kVar = j8kVar2;
                context2 = context8;
                j8kVar.getClass();
                k8kVarA = j8k.a((q6h) objV2);
                nsg nsgVar2 = ((zsg) ea0VarD.a.g.getValue()).f;
                h7kVar.v = context2;
                h7kVar.w = ea0VarD;
                h7kVar.x = k8kVarA;
                h7kVar.J = 2;
                objV = bf3.v(nsgVar2, h7kVar);
                if (objV != obj) {
                    ea0 ea0Var5 = ea0VarD;
                    k8kVar = k8kVarA;
                    objV2 = objV;
                    ea0Var = ea0Var5;
                    context3 = context2;
                    wv0Var = (wv0) objV2;
                    oyc oycVar3 = ((l7h) ea0Var.a.Z.getValue()).d;
                    h7kVar.v = context3;
                    h7kVar.w = ea0Var;
                    h7kVar.x = k8kVar;
                    h7kVar.y = wv0Var;
                    h7kVar.J = 3;
                    objV2 = bf3.v(oycVar3, h7kVar);
                    if (objV2 != obj) {
                        i4Var = (i4) objV2;
                        h7kVar.v = context3;
                        h7kVar.w = ea0Var;
                        h7kVar.x = k8kVar;
                        h7kVar.y = wv0Var;
                        h7kVar.z = i4Var;
                        h7kVar.J = 4;
                        objD = d(context3, ea0Var, h7kVar);
                        if (objD != obj) {
                            ea0Var2 = ea0Var;
                            i4Var2 = i4Var;
                            objV2 = objD;
                            context4 = context3;
                            wv0Var2 = wv0Var;
                            k8kVar2 = k8kVar;
                            context5 = (Context) objV2;
                            nwf nwfVar2 = ((u7k) ea0Var2.a.c0.getValue()).b;
                            h7kVar.v = context4;
                            h7kVar.w = ea0Var2;
                            h7kVar.x = k8kVar2;
                            h7kVar.y = wv0Var2;
                            h7kVar.z = i4Var2;
                            h7kVar.A = context5;
                            h7kVar.B = k8kVar2;
                            h7kVar.C = k8kVar2;
                            h7kVar.J = 5;
                            objV2 = bf3.v(nwfVar2, h7kVar);
                            if (objV2 != obj) {
                                k8kVar3 = k8kVar2;
                                k8kVar4 = k8kVar3;
                                iA = k8kVar2.a(((Number) objV2).intValue());
                                long jD2 = ((long) nsh.d(context4, wv0Var2, i4Var2, false)) << 32;
                                int iD2 = nsh.d(context4, wv0Var2, i4Var2, true);
                                h7kVar2 = h7kVar;
                                ym2VarD = k8kVar4.d(jD2, ((long) iD2) << 32);
                                h7kVar2.v = null;
                                h7kVar2.w = ea0Var2;
                                h7kVar2.x = null;
                                h7kVar2.y = null;
                                h7kVar2.z = null;
                                h7kVar2.A = context5;
                                h7kVar2.B = k8kVar3;
                                h7kVar2.C = wv0Var2;
                                h7kVar2.D = ym2VarD;
                                h7kVar2.G = iA;
                                h7kVar2.J = 6;
                                objA = f8k.d.a(ea0Var2, "CinopsysWidget", h7kVar2);
                                if (objA != obj) {
                                    ym2Var = ym2VarD;
                                    objV2 = objA;
                                    wv0Var3 = wv0Var2;
                                    context6 = context5;
                                    k8kVar5 = k8kVar3;
                                    ea0Var3 = ea0Var2;
                                    f8kVar = (f8k) objV2;
                                    jk3 jk3Var2 = (jk3) ea0Var3.g.b();
                                    wv0 wv0Var6 = ea0Var3.b;
                                    h7kVar2.v = null;
                                    h7kVar2.w = null;
                                    h7kVar2.x = null;
                                    h7kVar2.y = null;
                                    h7kVar2.z = null;
                                    h7kVar2.A = context6;
                                    h7kVar2.B = k8kVar5;
                                    h7kVar2.C = wv0Var3;
                                    h7kVar2.D = ym2Var;
                                    h7kVar2.E = f8kVar;
                                    h7kVar2.F = ea0Var3;
                                    h7kVar2.G = iA;
                                    h7kVar2.J = 7;
                                    objL = li3.c.l(jk3Var2, wv0Var6, h7kVar2);
                                    if (objL != obj) {
                                        f8kVar2 = f8kVar;
                                        ym2Var2 = ym2Var;
                                        wv0Var4 = wv0Var3;
                                        objV2 = objL;
                                        context7 = context6;
                                        return new l7k(context7, k8kVar5, iA, wv0Var4, ym2Var2, f8kVar2, ea0Var3, (li3) objV2);
                                    }
                                }
                            }
                        }
                    }
                }
                return obj;
            case 2:
                k8k k8kVar6 = (k8k) h7kVar.x;
                ea0 ea0Var6 = h7kVar.w;
                Context context9 = h7kVar.v;
                d26.N(objV2);
                context3 = context9;
                ea0Var = ea0Var6;
                k8kVar = k8kVar6;
                wv0Var = (wv0) objV2;
                oyc oycVar4 = ((l7h) ea0Var.a.Z.getValue()).d;
                h7kVar.v = context3;
                h7kVar.w = ea0Var;
                h7kVar.x = k8kVar;
                h7kVar.y = wv0Var;
                h7kVar.J = 3;
                objV2 = bf3.v(oycVar4, h7kVar);
                if (objV2 != obj) {
                    i4Var = (i4) objV2;
                    h7kVar.v = context3;
                    h7kVar.w = ea0Var;
                    h7kVar.x = k8kVar;
                    h7kVar.y = wv0Var;
                    h7kVar.z = i4Var;
                    h7kVar.J = 4;
                    objD = d(context3, ea0Var, h7kVar);
                    if (objD != obj) {
                        ea0Var2 = ea0Var;
                        i4Var2 = i4Var;
                        objV2 = objD;
                        context4 = context3;
                        wv0Var2 = wv0Var;
                        k8kVar2 = k8kVar;
                        context5 = (Context) objV2;
                        nwf nwfVar3 = ((u7k) ea0Var2.a.c0.getValue()).b;
                        h7kVar.v = context4;
                        h7kVar.w = ea0Var2;
                        h7kVar.x = k8kVar2;
                        h7kVar.y = wv0Var2;
                        h7kVar.z = i4Var2;
                        h7kVar.A = context5;
                        h7kVar.B = k8kVar2;
                        h7kVar.C = k8kVar2;
                        h7kVar.J = 5;
                        objV2 = bf3.v(nwfVar3, h7kVar);
                        if (objV2 != obj) {
                            k8kVar3 = k8kVar2;
                            k8kVar4 = k8kVar3;
                            iA = k8kVar2.a(((Number) objV2).intValue());
                            long jD3 = ((long) nsh.d(context4, wv0Var2, i4Var2, false)) << 32;
                            int iD3 = nsh.d(context4, wv0Var2, i4Var2, true);
                            h7kVar2 = h7kVar;
                            ym2VarD = k8kVar4.d(jD3, ((long) iD3) << 32);
                            h7kVar2.v = null;
                            h7kVar2.w = ea0Var2;
                            h7kVar2.x = null;
                            h7kVar2.y = null;
                            h7kVar2.z = null;
                            h7kVar2.A = context5;
                            h7kVar2.B = k8kVar3;
                            h7kVar2.C = wv0Var2;
                            h7kVar2.D = ym2VarD;
                            h7kVar2.G = iA;
                            h7kVar2.J = 6;
                            objA = f8k.d.a(ea0Var2, "CinopsysWidget", h7kVar2);
                            if (objA != obj) {
                                ym2Var = ym2VarD;
                                objV2 = objA;
                                wv0Var3 = wv0Var2;
                                context6 = context5;
                                k8kVar5 = k8kVar3;
                                ea0Var3 = ea0Var2;
                                f8kVar = (f8k) objV2;
                                jk3 jk3Var3 = (jk3) ea0Var3.g.b();
                                wv0 wv0Var7 = ea0Var3.b;
                                h7kVar2.v = null;
                                h7kVar2.w = null;
                                h7kVar2.x = null;
                                h7kVar2.y = null;
                                h7kVar2.z = null;
                                h7kVar2.A = context6;
                                h7kVar2.B = k8kVar5;
                                h7kVar2.C = wv0Var3;
                                h7kVar2.D = ym2Var;
                                h7kVar2.E = f8kVar;
                                h7kVar2.F = ea0Var3;
                                h7kVar2.G = iA;
                                h7kVar2.J = 7;
                                objL = li3.c.l(jk3Var3, wv0Var7, h7kVar2);
                                if (objL != obj) {
                                    f8kVar2 = f8kVar;
                                    ym2Var2 = ym2Var;
                                    wv0Var4 = wv0Var3;
                                    objV2 = objL;
                                    context7 = context6;
                                    return new l7k(context7, k8kVar5, iA, wv0Var4, ym2Var2, f8kVar2, ea0Var3, (li3) objV2);
                                }
                            }
                        }
                    }
                }
                return obj;
            case 3:
                wv0Var = h7kVar.y;
                k8kVar = (k8k) h7kVar.x;
                ea0Var = h7kVar.w;
                context3 = h7kVar.v;
                d26.N(objV2);
                i4Var = (i4) objV2;
                h7kVar.v = context3;
                h7kVar.w = ea0Var;
                h7kVar.x = k8kVar;
                h7kVar.y = wv0Var;
                h7kVar.z = i4Var;
                h7kVar.J = 4;
                objD = d(context3, ea0Var, h7kVar);
                if (objD != obj) {
                    ea0Var2 = ea0Var;
                    i4Var2 = i4Var;
                    objV2 = objD;
                    context4 = context3;
                    wv0Var2 = wv0Var;
                    k8kVar2 = k8kVar;
                    context5 = (Context) objV2;
                    nwf nwfVar4 = ((u7k) ea0Var2.a.c0.getValue()).b;
                    h7kVar.v = context4;
                    h7kVar.w = ea0Var2;
                    h7kVar.x = k8kVar2;
                    h7kVar.y = wv0Var2;
                    h7kVar.z = i4Var2;
                    h7kVar.A = context5;
                    h7kVar.B = k8kVar2;
                    h7kVar.C = k8kVar2;
                    h7kVar.J = 5;
                    objV2 = bf3.v(nwfVar4, h7kVar);
                    if (objV2 != obj) {
                        k8kVar3 = k8kVar2;
                        k8kVar4 = k8kVar3;
                        iA = k8kVar2.a(((Number) objV2).intValue());
                        long jD4 = ((long) nsh.d(context4, wv0Var2, i4Var2, false)) << 32;
                        int iD4 = nsh.d(context4, wv0Var2, i4Var2, true);
                        h7kVar2 = h7kVar;
                        ym2VarD = k8kVar4.d(jD4, ((long) iD4) << 32);
                        h7kVar2.v = null;
                        h7kVar2.w = ea0Var2;
                        h7kVar2.x = null;
                        h7kVar2.y = null;
                        h7kVar2.z = null;
                        h7kVar2.A = context5;
                        h7kVar2.B = k8kVar3;
                        h7kVar2.C = wv0Var2;
                        h7kVar2.D = ym2VarD;
                        h7kVar2.G = iA;
                        h7kVar2.J = 6;
                        objA = f8k.d.a(ea0Var2, "CinopsysWidget", h7kVar2);
                        if (objA != obj) {
                            ym2Var = ym2VarD;
                            objV2 = objA;
                            wv0Var3 = wv0Var2;
                            context6 = context5;
                            k8kVar5 = k8kVar3;
                            ea0Var3 = ea0Var2;
                            f8kVar = (f8k) objV2;
                            jk3 jk3Var4 = (jk3) ea0Var3.g.b();
                            wv0 wv0Var8 = ea0Var3.b;
                            h7kVar2.v = null;
                            h7kVar2.w = null;
                            h7kVar2.x = null;
                            h7kVar2.y = null;
                            h7kVar2.z = null;
                            h7kVar2.A = context6;
                            h7kVar2.B = k8kVar5;
                            h7kVar2.C = wv0Var3;
                            h7kVar2.D = ym2Var;
                            h7kVar2.E = f8kVar;
                            h7kVar2.F = ea0Var3;
                            h7kVar2.G = iA;
                            h7kVar2.J = 7;
                            objL = li3.c.l(jk3Var4, wv0Var8, h7kVar2);
                            if (objL != obj) {
                                f8kVar2 = f8kVar;
                                ym2Var2 = ym2Var;
                                wv0Var4 = wv0Var3;
                                objV2 = objL;
                                context7 = context6;
                                return new l7k(context7, k8kVar5, iA, wv0Var4, ym2Var2, f8kVar2, ea0Var3, (li3) objV2);
                            }
                        }
                    }
                }
                return obj;
            case 4:
                i4 i4Var3 = h7kVar.z;
                wv0Var = h7kVar.y;
                k8kVar = (k8k) h7kVar.x;
                ea0 ea0Var7 = h7kVar.w;
                context3 = h7kVar.v;
                d26.N(objV2);
                ea0Var2 = ea0Var7;
                i4Var2 = i4Var3;
                context4 = context3;
                wv0Var2 = wv0Var;
                k8kVar2 = k8kVar;
                context5 = (Context) objV2;
                nwf nwfVar5 = ((u7k) ea0Var2.a.c0.getValue()).b;
                h7kVar.v = context4;
                h7kVar.w = ea0Var2;
                h7kVar.x = k8kVar2;
                h7kVar.y = wv0Var2;
                h7kVar.z = i4Var2;
                h7kVar.A = context5;
                h7kVar.B = k8kVar2;
                h7kVar.C = k8kVar2;
                h7kVar.J = 5;
                objV2 = bf3.v(nwfVar5, h7kVar);
                if (objV2 != obj) {
                    k8kVar3 = k8kVar2;
                    k8kVar4 = k8kVar3;
                    iA = k8kVar2.a(((Number) objV2).intValue());
                    long jD5 = ((long) nsh.d(context4, wv0Var2, i4Var2, false)) << 32;
                    int iD5 = nsh.d(context4, wv0Var2, i4Var2, true);
                    h7kVar2 = h7kVar;
                    ym2VarD = k8kVar4.d(jD5, ((long) iD5) << 32);
                    h7kVar2.v = null;
                    h7kVar2.w = ea0Var2;
                    h7kVar2.x = null;
                    h7kVar2.y = null;
                    h7kVar2.z = null;
                    h7kVar2.A = context5;
                    h7kVar2.B = k8kVar3;
                    h7kVar2.C = wv0Var2;
                    h7kVar2.D = ym2VarD;
                    h7kVar2.G = iA;
                    h7kVar2.J = 6;
                    objA = f8k.d.a(ea0Var2, "CinopsysWidget", h7kVar2);
                    if (objA != obj) {
                        ym2Var = ym2VarD;
                        objV2 = objA;
                        wv0Var3 = wv0Var2;
                        context6 = context5;
                        k8kVar5 = k8kVar3;
                        ea0Var3 = ea0Var2;
                        f8kVar = (f8k) objV2;
                        jk3 jk3Var5 = (jk3) ea0Var3.g.b();
                        wv0 wv0Var9 = ea0Var3.b;
                        h7kVar2.v = null;
                        h7kVar2.w = null;
                        h7kVar2.x = null;
                        h7kVar2.y = null;
                        h7kVar2.z = null;
                        h7kVar2.A = context6;
                        h7kVar2.B = k8kVar5;
                        h7kVar2.C = wv0Var3;
                        h7kVar2.D = ym2Var;
                        h7kVar2.E = f8kVar;
                        h7kVar2.F = ea0Var3;
                        h7kVar2.G = iA;
                        h7kVar2.J = 7;
                        objL = li3.c.l(jk3Var5, wv0Var9, h7kVar2);
                        if (objL != obj) {
                            f8kVar2 = f8kVar;
                            ym2Var2 = ym2Var;
                            wv0Var4 = wv0Var3;
                            objV2 = objL;
                            context7 = context6;
                            return new l7k(context7, k8kVar5, iA, wv0Var4, ym2Var2, f8kVar2, ea0Var3, (li3) objV2);
                        }
                    }
                }
                return obj;
            case 5:
                k8kVar2 = (k8k) h7kVar.C;
                k8kVar3 = h7kVar.B;
                context5 = h7kVar.A;
                i4Var2 = h7kVar.z;
                wv0Var2 = h7kVar.y;
                k8kVar4 = (k8k) h7kVar.x;
                ea0Var2 = h7kVar.w;
                context4 = h7kVar.v;
                d26.N(objV2);
                iA = k8kVar2.a(((Number) objV2).intValue());
                long jD6 = ((long) nsh.d(context4, wv0Var2, i4Var2, false)) << 32;
                int iD6 = nsh.d(context4, wv0Var2, i4Var2, true);
                h7kVar2 = h7kVar;
                ym2VarD = k8kVar4.d(jD6, ((long) iD6) << 32);
                h7kVar2.v = null;
                h7kVar2.w = ea0Var2;
                h7kVar2.x = null;
                h7kVar2.y = null;
                h7kVar2.z = null;
                h7kVar2.A = context5;
                h7kVar2.B = k8kVar3;
                h7kVar2.C = wv0Var2;
                h7kVar2.D = ym2VarD;
                h7kVar2.G = iA;
                h7kVar2.J = 6;
                objA = f8k.d.a(ea0Var2, "CinopsysWidget", h7kVar2);
                if (objA != obj) {
                    ym2Var = ym2VarD;
                    objV2 = objA;
                    wv0Var3 = wv0Var2;
                    context6 = context5;
                    k8kVar5 = k8kVar3;
                    ea0Var3 = ea0Var2;
                    f8kVar = (f8k) objV2;
                    jk3 jk3Var6 = (jk3) ea0Var3.g.b();
                    wv0 wv0Var10 = ea0Var3.b;
                    h7kVar2.v = null;
                    h7kVar2.w = null;
                    h7kVar2.x = null;
                    h7kVar2.y = null;
                    h7kVar2.z = null;
                    h7kVar2.A = context6;
                    h7kVar2.B = k8kVar5;
                    h7kVar2.C = wv0Var3;
                    h7kVar2.D = ym2Var;
                    h7kVar2.E = f8kVar;
                    h7kVar2.F = ea0Var3;
                    h7kVar2.G = iA;
                    h7kVar2.J = 7;
                    objL = li3.c.l(jk3Var6, wv0Var10, h7kVar2);
                    if (objL != obj) {
                        f8kVar2 = f8kVar;
                        ym2Var2 = ym2Var;
                        wv0Var4 = wv0Var3;
                        objV2 = objL;
                        context7 = context6;
                        return new l7k(context7, k8kVar5, iA, wv0Var4, ym2Var2, f8kVar2, ea0Var3, (li3) objV2);
                    }
                }
                return obj;
            case 6:
                iA = h7kVar.G;
                ym2 ym2Var3 = h7kVar.D;
                wv0Var3 = (wv0) h7kVar.C;
                k8kVar5 = h7kVar.B;
                Context context10 = h7kVar.A;
                ea0 ea0Var8 = h7kVar.w;
                d26.N(objV2);
                h7kVar2 = h7kVar;
                ym2Var = ym2Var3;
                ea0Var3 = ea0Var8;
                context6 = context10;
                f8kVar = (f8k) objV2;
                jk3 jk3Var7 = (jk3) ea0Var3.g.b();
                wv0 wv0Var11 = ea0Var3.b;
                h7kVar2.v = null;
                h7kVar2.w = null;
                h7kVar2.x = null;
                h7kVar2.y = null;
                h7kVar2.z = null;
                h7kVar2.A = context6;
                h7kVar2.B = k8kVar5;
                h7kVar2.C = wv0Var3;
                h7kVar2.D = ym2Var;
                h7kVar2.E = f8kVar;
                h7kVar2.F = ea0Var3;
                h7kVar2.G = iA;
                h7kVar2.J = 7;
                objL = li3.c.l(jk3Var7, wv0Var11, h7kVar2);
                if (objL != obj) {
                    f8kVar2 = f8kVar;
                    ym2Var2 = ym2Var;
                    wv0Var4 = wv0Var3;
                    objV2 = objL;
                    context7 = context6;
                    return new l7k(context7, k8kVar5, iA, wv0Var4, ym2Var2, f8kVar2, ea0Var3, (li3) objV2);
                }
                return obj;
            case 7:
                iA = h7kVar.G;
                ea0Var3 = h7kVar.F;
                f8k f8kVar3 = h7kVar.E;
                ym2 ym2Var4 = h7kVar.D;
                wv0 wv0Var12 = (wv0) h7kVar.C;
                k8kVar5 = h7kVar.B;
                Context context11 = h7kVar.A;
                d26.N(objV2);
                f8kVar2 = f8kVar3;
                ym2Var2 = ym2Var4;
                wv0Var4 = wv0Var12;
                context7 = context11;
                return new l7k(context7, k8kVar5, iA, wv0Var4, ym2Var2, f8kVar2, ea0Var3, (li3) objV2);
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Context context, ea0 ea0Var, la3 la3Var) {
        i7k i7kVar;
        bgd bgdVar;
        if (la3Var instanceof i7k) {
            i7kVar = (i7k) la3Var;
            int i = i7kVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                i7kVar.z = i - Integer.MIN_VALUE;
            } else {
                i7kVar = new i7k(this, la3Var);
            }
        } else {
            i7kVar = new i7k(this, la3Var);
        }
        Object obj = i7kVar.x;
        jc3 jc3Var = jc3.q;
        int i2 = i7kVar.z;
        if (i2 == 0) {
            d26.N(obj);
            bgd bgdVar2 = bgd.R;
            ba1 ba1Var = ((hg7) ea0Var.a.E.getValue()).f;
            i7kVar.v = bgdVar2;
            i7kVar.w = context;
            i7kVar.z = 1;
            Object objV = bf3.v(ba1Var, i7kVar);
            if (objV == jc3Var) {
                return jc3Var;
            }
            bgdVar = bgdVar2;
            obj = objV;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            context = i7kVar.w;
            bgdVar = i7kVar.v;
            d26.N(obj);
        }
        kb0 kb0Var = (kb0) obj;
        bgdVar.getClass();
        context.getClass();
        kb0Var.getClass();
        Locale localeForLanguageTag = Locale.forLanguageTag(kb0Var.t);
        gu3 gu3Var = gu3.a;
        localeForLanguageTag.getClass();
        hu huVar = hu.a;
        hu.b = localeForLanguageTag;
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(localeForLanguageTag);
        configuration.setLocales(new LocaleList(localeForLanguageTag));
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        contextCreateConfigurationContext.getClass();
        return contextCreateConfigurationContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Context context, String str, la3 la3Var) {
        lck lckVar;
        if (la3Var instanceof lck) {
            lckVar = (lck) la3Var;
            int i = lckVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lckVar.x = i - Integer.MIN_VALUE;
            } else {
                lckVar = new lck(this, la3Var);
            }
        } else {
            lckVar = new lck(this, la3Var);
        }
        Object objS = lckVar.v;
        int i2 = lckVar.x;
        boolean z = true;
        if (i2 == 0) {
            d26.N(objS);
            context.getClass();
            gck gckVarE = gck.e(context);
            gckVarE.getClass();
            ox1 ox1VarR = z6e.R(gckVarE.c, gckVarE.d, str);
            lckVar.x = 1;
            objS = jn4.s(ox1VarR, lckVar);
            jc3 jc3Var = jc3.q;
            if (objS == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objS);
        }
        List list = (List) objS;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (bn1.O(dck.t, dck.q).contains(((eck) list.get(i3)).b)) {
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }

    @Override // defpackage.ka3
    public final Object h(nfl nflVar) {
        gok gokVarE;
        w8l w8lVar = (w8l) nflVar.h();
        vbl vblVarZ = xbl.z();
        String str = w8lVar.q;
        vblVarZ.c();
        ((xbl) vblVarZ.t).A(str);
        String str2 = w8lVar.u;
        vblVarZ.c();
        ((xbl) vblVarZ.t).C(str2);
        boolean z = w8lVar.x;
        vblVarZ.c();
        ((xbl) vblVarZ.t).F(z);
        long j = w8lVar.y;
        vblVarZ.c();
        ((xbl) vblVarZ.t).G(j);
        byte[] bArr = w8lVar.t;
        if (bArr != null) {
            nnk nnkVarM = onk.m(bArr, 0, bArr.length);
            vblVarZ.c();
            ((xbl) vblVarZ.t).B(nnkVarM);
        }
        for (t8l t8lVar : w8lVar.v) {
            for (g9l g9lVar : t8lVar.t) {
                int i = g9lVar.y;
                String str3 = g9lVar.q;
                if (i == 1) {
                    zbl zblVarZ = bcl.z();
                    zblVarZ.h(str3);
                    if (i != 1) {
                        ds.i("Not a long type");
                        return null;
                    }
                    long j2 = g9lVar.t;
                    zblVarZ.c();
                    ((bcl) zblVarZ.t).C(j2);
                    gokVarE = zblVarZ.e();
                } else if (i == 2) {
                    zbl zblVarZ2 = bcl.z();
                    zblVarZ2.h(str3);
                    if (i != 2) {
                        ds.i("Not a boolean type");
                        return null;
                    }
                    boolean z2 = g9lVar.u;
                    zblVarZ2.c();
                    ((bcl) zblVarZ2.t).D(z2);
                    gokVarE = zblVarZ2.e();
                } else if (i == 3) {
                    zbl zblVarZ3 = bcl.z();
                    zblVarZ3.h(str3);
                    if (i != 3) {
                        ds.i("Not a double type");
                        return null;
                    }
                    double d = g9lVar.v;
                    zblVarZ3.c();
                    ((bcl) zblVarZ3.t).E(d);
                    gokVarE = zblVarZ3.e();
                } else if (i == 4) {
                    zbl zblVarZ4 = bcl.z();
                    zblVarZ4.h(str3);
                    if (i != 4) {
                        ds.i("Not a String type");
                        return null;
                    }
                    String str4 = g9lVar.w;
                    ual.p(str4);
                    zblVarZ4.c();
                    ((bcl) zblVarZ4.t).F(str4);
                    gokVarE = zblVarZ4.e();
                } else {
                    if (i != 5) {
                        ds.i(bjb.s(new StringBuilder(String.valueOf(i).length() + 24), "Unrecognized flag type: ", i));
                        return null;
                    }
                    zbl zblVarZ5 = bcl.z();
                    zblVarZ5.h(str3);
                    if (i != 5) {
                        ds.i("Not a bytes type");
                        return null;
                    }
                    byte[] bArr2 = g9lVar.x;
                    ual.p(bArr2);
                    nnk nnkVarM2 = onk.m(bArr2, 0, bArr2.length);
                    zblVarZ5.c();
                    ((bcl) zblVarZ5.t).G(nnkVarM2);
                    gokVarE = zblVarZ5.e();
                }
                vblVarZ.c();
                ((xbl) vblVarZ.t).D((bcl) gokVarE);
            }
            String[] strArr = t8lVar.u;
            if (strArr != null) {
                for (String str5 : strArr) {
                    vblVarZ.c();
                    ((xbl) vblVarZ.t).E(str5);
                }
            }
        }
        return (xbl) vblVarZ.e();
    }
}
