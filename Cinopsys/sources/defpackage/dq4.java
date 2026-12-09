package defpackage;

import android.os.Build;
import com.cinopsys.movieshows.R;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dq4 {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;
    public static jw6 g;
    public static jw6 h;
    public static jw6 i;

    /* JADX WARN: Code duplicated, block: B:116:0x01ba A[PHI: r16
      0x01ba: PHI (r16v2 h4a) = (r16v1 h4a), (r16v1 h4a), (r16v1 h4a), (r16v4 h4a) binds: [B:93:0x016d, B:95:0x0173, B:97:0x0177, B:114:0x01b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:155:0x024c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0253 A[ADDED_TO_REGION, LOOP:9: B:157:0x0253->B:163:0x0264, LOOP_START, PHI: r14
      0x0253: PHI (r14v3 int) = (r14v2 int), (r14v4 int) binds: [B:156:0x0251, B:163:0x0264] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:158:0x0255  */
    /* JADX WARN: Code duplicated, block: B:160:0x025f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x0261  */
    /* JADX WARN: Code duplicated, block: B:162:0x0263  */
    /* JADX WARN: Code duplicated, block: B:164:0x026a  */
    /* JADX WARN: Code duplicated, block: B:166:0x0270  */
    /* JADX WARN: Code duplicated, block: B:170:0x027c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:207:0x0279 A[SYNTHETIC] */
    public static final boolean A(lk5 lk5Var) {
        h4a h4aVar;
        byte b2;
        int i2;
        lk5 lk5Var2;
        gk5 gk5Var;
        aca acaVar;
        boolean z;
        aca acaVar2;
        gq4.c0(lk5Var);
        uj5 uj5Var = (uj5) ((gt) rn3.T(lk5Var)).getFocusOwner();
        lk5 lk5VarG = uj5Var.g();
        gk5 gk5VarY1 = lk5Var.y1();
        if (lk5VarG == lk5Var) {
            lk5Var.u1(gk5VarY1, gk5VarY1);
            return true;
        }
        if ((lk5VarG == null || lk5VarG.G) && !lk5Var.G && !((uj5) ((gt) rn3.T(lk5Var)).getFocusOwner()).a.F()) {
            return false;
        }
        if (lk5VarG != null) {
            h4aVar = new h4a(0, new lk5[16]);
            if (!lk5VarG.q.F) {
                j17.c("visitAncestors called on an unattached node");
            }
            rr9 rr9Var = lk5VarG.q.w;
            ci7 ci7VarS = rn3.S(lk5VarG);
            while (ci7VarS != null) {
                if ((((rr9) ci7VarS.Y.g).v & 1024) != 0) {
                    while (rr9Var != null) {
                        if ((rr9Var.u & 1024) != 0) {
                            rr9 rr9VarK = rr9Var;
                            h4a h4aVar2 = null;
                            while (rr9VarK != null) {
                                if (rr9VarK instanceof lk5) {
                                    h4aVar.b((lk5) rr9VarK);
                                } else if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                                    int i3 = 0;
                                    for (rr9 rr9Var2 = ((sz3) rr9VarK).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                                        if ((rr9Var2.u & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                rr9VarK = rr9Var2;
                                            } else {
                                                if (h4aVar2 == null) {
                                                    h4aVar2 = new h4a(0, new rr9[16]);
                                                }
                                                if (rr9VarK != null) {
                                                    h4aVar2.b(rr9VarK);
                                                    rr9VarK = null;
                                                }
                                                h4aVar2.b(rr9Var2);
                                            }
                                        }
                                    }
                                    if (i3 != 1) {
                                    }
                                }
                                rr9VarK = rn3.K(h4aVar2);
                            }
                        }
                        rr9Var = rr9Var.w;
                    }
                }
                ci7VarS = ci7VarS.v();
                rr9Var = (ci7VarS == null || (acaVar2 = ci7VarS.Y) == null) ? null : (oxg) acaVar2.f;
            }
        } else {
            h4aVar = null;
        }
        Object[] objArr = new lk5[16];
        Object[] objArr2 = new lk5[16];
        if (!lk5Var.q.F) {
            j17.c("visitAncestors called on an unattached node");
        }
        rr9 rr9Var3 = lk5Var.q.w;
        ci7 ci7VarS2 = rn3.S(lk5Var);
        boolean z2 = true;
        int i4 = 0;
        int i5 = 0;
        while (ci7VarS2 != null) {
            if ((((rr9) ci7VarS2.Y.g).v & 1024) != 0) {
                while (rr9Var3 != null) {
                    if ((rr9Var3.u & 1024) != 0) {
                        rr9 rr9VarK2 = rr9Var3;
                        h4a h4aVar3 = null;
                        while (rr9VarK2 != null) {
                            if (rr9VarK2 instanceof lk5) {
                                lk5 lk5Var3 = (lk5) rr9VarK2;
                                if (e77.i(h4aVar != null ? Boolean.valueOf(h4aVar.l(lk5Var3)) : null, Boolean.TRUE)) {
                                    int i6 = i4 + 1;
                                    if (objArr.length < i6) {
                                        int length = objArr.length;
                                        Object[] objArr3 = new Object[Math.max(i6, length << 1)];
                                        System.arraycopy(objArr, 0, objArr3, 0, length);
                                        objArr = objArr3;
                                    }
                                    objArr[i4] = lk5Var3;
                                    i4 = i6;
                                } else {
                                    uj5Var = uj5Var;
                                    int i7 = i5 + 1;
                                    if (objArr2.length < i7) {
                                        int length2 = objArr2.length;
                                        Object[] objArr4 = new Object[Math.max(i7, length2 << 1)];
                                        System.arraycopy(objArr2, 0, objArr4, 0, length2);
                                        objArr2 = objArr4;
                                    }
                                    objArr2[i5] = lk5Var3;
                                    i5 = i7;
                                }
                                if (lk5Var3 == lk5VarG) {
                                    z2 = false;
                                }
                                z = false;
                            } else {
                                uj5Var = uj5Var;
                                z = true;
                            }
                            if (z && (rr9VarK2.u & 1024) != 0 && (rr9VarK2 instanceof sz3)) {
                                int i8 = 0;
                                for (rr9 rr9Var4 = ((sz3) rr9VarK2).H; rr9Var4 != null; rr9Var4 = rr9Var4.x) {
                                    if ((rr9Var4.u & 1024) != 0) {
                                        int i9 = i8 + 1;
                                        if (i9 == 1) {
                                            rr9VarK2 = rr9Var4;
                                            i9 = i9;
                                        } else {
                                            h4a h4aVar4 = h4aVar3 == null ? new h4a(0, new rr9[16]) : h4aVar3;
                                            if (rr9VarK2 != null) {
                                                h4aVar4.b(rr9VarK2);
                                                rr9VarK2 = null;
                                            }
                                            h4aVar4.b(rr9Var4);
                                            h4aVar3 = h4aVar4;
                                        }
                                        i8 = i9;
                                    }
                                }
                                if (i8 != 1) {
                                    rr9VarK2 = rn3.K(h4aVar3);
                                }
                            } else {
                                rr9VarK2 = rn3.K(h4aVar3);
                            }
                            uj5Var = uj5Var;
                        }
                    }
                    rr9Var3 = rr9Var3.w;
                    uj5Var = uj5Var;
                }
            }
            uj5 uj5Var2 = uj5Var;
            ci7VarS2 = ci7VarS2.v();
            rr9Var3 = (ci7VarS2 == null || (acaVar = ci7VarS2.Y) == null) ? null : (oxg) acaVar.f;
            uj5Var = uj5Var2;
        }
        uj5 uj5Var3 = uj5Var;
        if (!z2 || lk5VarG == null) {
            b2 = 0;
        } else {
            b2 = 0;
            if (!B(lk5VarG, false)) {
                return false;
            }
        }
        ual.T(lk5Var, new ok5(lk5Var, b2));
        int iOrdinal = lk5Var.y1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ((uj5) ((gt) rn3.T(lk5Var)).getFocusOwner()).j(lk5Var);
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    qp3.c();
                    return false;
                }
                ((uj5) ((gt) rn3.T(lk5Var)).getFocusOwner()).j(lk5Var);
            }
        }
        gk5 gk5Var2 = gk5.u;
        gk5 gk5Var3 = gk5.q;
        if (z2 && lk5VarG != null) {
            lk5VarG.u1(gk5Var3, gk5Var2);
        }
        gk5 gk5Var4 = gk5.t;
        if (h4aVar != null) {
            int i10 = h4aVar.u - 1;
            Object[] objArr5 = h4aVar.q;
            if (i10 < objArr5.length) {
                while (i10 >= 0) {
                    lk5 lk5Var4 = (lk5) objArr5[i10];
                    if (uj5Var3.g() == lk5Var) {
                        lk5Var4.u1(gk5Var4, gk5Var2);
                        i10--;
                    }
                }
                i2 = i5 - 1;
                if (i2 < objArr2.length) {
                    while (i2 >= 0) {
                        lk5Var2 = (lk5) objArr2[i2];
                        if (uj5Var3.g() == lk5Var) {
                            if (lk5Var2 == lk5VarG) {
                                gk5Var = gk5Var3;
                            } else {
                                gk5Var = gk5Var2;
                            }
                            lk5Var2.u1(gk5Var, gk5Var4);
                            i2--;
                        }
                    }
                    if (uj5Var3.g() == lk5Var) {
                        lk5Var.u1(gk5VarY1, gk5Var3);
                        if (uj5Var3.g() != lk5Var) {
                            return true;
                        }
                    }
                } else if (uj5Var3.g() == lk5Var) {
                    lk5Var.u1(gk5VarY1, gk5Var3);
                    if (uj5Var3.g() != lk5Var) {
                        return true;
                    }
                }
            } else {
                i2 = i5 - 1;
                if (i2 < objArr2.length) {
                    while (i2 >= 0) {
                        lk5Var2 = (lk5) objArr2[i2];
                        if (uj5Var3.g() == lk5Var) {
                            if (lk5Var2 == lk5VarG) {
                                gk5Var = gk5Var3;
                            } else {
                                gk5Var = gk5Var2;
                            }
                            lk5Var2.u1(gk5Var, gk5Var4);
                            i2--;
                        }
                    }
                    if (uj5Var3.g() == lk5Var) {
                        lk5Var.u1(gk5VarY1, gk5Var3);
                        if (uj5Var3.g() != lk5Var) {
                            return true;
                        }
                    }
                } else if (uj5Var3.g() == lk5Var) {
                    lk5Var.u1(gk5VarY1, gk5Var3);
                    if (uj5Var3.g() != lk5Var) {
                        return true;
                    }
                }
            }
        } else {
            i2 = i5 - 1;
            if (i2 < objArr2.length) {
                while (i2 >= 0) {
                    lk5Var2 = (lk5) objArr2[i2];
                    if (uj5Var3.g() == lk5Var) {
                        if (lk5Var2 == lk5VarG) {
                            gk5Var = gk5Var3;
                        } else {
                            gk5Var = gk5Var2;
                        }
                        lk5Var2.u1(gk5Var, gk5Var4);
                        i2--;
                    }
                }
                if (uj5Var3.g() == lk5Var) {
                    lk5Var.u1(gk5VarY1, gk5Var3);
                    if (uj5Var3.g() != lk5Var) {
                        return true;
                    }
                }
            } else if (uj5Var3.g() == lk5Var) {
                lk5Var.u1(gk5VarY1, gk5Var3);
                if (uj5Var3.g() != lk5Var) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean B(lk5 lk5Var, boolean z) {
        int iOrdinal = lk5Var.y1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                lk5 lk5VarP = gq4.P(lk5Var);
                if (!(lk5VarP != null ? B(lk5VarP, z) : true)) {
                    return false;
                }
                lk5Var.u1(gk5.t, gk5.u);
                return true;
            }
            if (iOrdinal == 2) {
                return z;
            }
            if (iOrdinal != 3) {
                qp3.c();
                return false;
            }
        }
        return true;
    }

    public static final ArrayList C(List list) {
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        for (Object objC : list) {
            if (objC instanceof Map) {
                objC = v7h.n0((Map) objC);
            } else if (objC instanceof List) {
                objC = C((List) objC);
            } else if (e77.i(objC, JSONObject.NULL)) {
                objC = null;
            }
            arrayList.add(objC);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0087 A[PHI: r11
      0x0087: PHI (r11v9 java.lang.String) = (r11v4 java.lang.String), (r11v11 java.lang.String) binds: [B:40:0x0085, B:35:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x009a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public static final eg D(bs5 bs5Var) {
        yyh yyhVar;
        String strValueOf;
        yyh yyhVar2;
        gg ggVar;
        String str;
        Integer num;
        bs5Var.getClass();
        mui muiVar = bs5Var.b;
        boolean zG = muiVar.g();
        ixh ixhVar = muiVar.f;
        hai haiVar = muiVar.g;
        l1i l1iVar = muiVar.e;
        if (zG) {
            if (l1iVar != null) {
                yyhVar = l1iVar.c;
            } else {
                yyhVar = null;
            }
        } else if (haiVar != null) {
            yyhVar = haiVar.c;
        } else {
            yyhVar = null;
        }
        if (yyhVar == null || (strValueOf = String.valueOf(yyhVar.a)) == null) {
            return null;
        }
        Integer num2 = (!muiVar.g() ? !(haiVar == null || (yyhVar2 = haiVar.c) == null) : !(l1iVar == null || (yyhVar2 = l1iVar.c) == null)) ? null : yyhVar2.d;
        String strM = tb2.m("trakt-", muiVar.a);
        o85 o85Var = bs5Var.a;
        fg fgVar = new fg(o85Var.a, o85Var.b, o85Var.c, o85Var.d);
        if (muiVar.g()) {
            ggVar = gg.q;
        } else {
            ggVar = muiVar.f() ? gg.u : gg.t;
        }
        String str2 = "";
        if (muiVar.g()) {
            str = l1iVar != null ? l1iVar.a : null;
            if (str != null) {
                str2 = str;
            }
        } else {
            str = haiVar != null ? haiVar.a : null;
            if (str != null) {
                str2 = str;
            }
        }
        if (muiVar.g()) {
            if (l1iVar != null) {
                num = l1iVar.b;
            } else {
                num = null;
            }
        } else if (haiVar != null) {
            num = haiVar.b;
        } else {
            num = null;
        }
        String strC = muiVar.c();
        String strA = muiVar.a();
        Integer numValueOf = ixhVar != null ? Integer.valueOf(ixhVar.a) : null;
        Integer numValueOf2 = ixhVar != null ? Integer.valueOf(ixhVar.b) : null;
        ixh ixhVar2 = muiVar.f;
        return new eg(strM, fgVar, ggVar, strValueOf, num2, str2, num, strC, strA, numValueOf, numValueOf2, ixhVar2 != null ? ixhVar2.c : null, null, muiVar.b, null, muiVar, 4096);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object E(wa7 wa7Var) {
        Long lValueOf;
        Long lValueOf2 = null;
        if (wa7Var instanceof mb7) {
            return null;
        }
        if (!(wa7Var instanceof zb7)) {
            if (wa7Var instanceof pb7) {
                return F((pb7) wa7Var);
            }
            if (!(wa7Var instanceof ja7)) {
                qp3.c();
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) wa7Var).iterator();
            while (it.hasNext()) {
                Object objE = E((wa7) it.next());
                if (objE != null) {
                    arrayList.add(objE);
                }
            }
            return arrayList;
        }
        zb7 zb7Var = (zb7) wa7Var;
        if (zb7Var.f()) {
            return zb7Var.d();
        }
        if (xa7.d(zb7Var) != null) {
            Boolean boolD = xa7.d(zb7Var);
            boolD.getClass();
            return boolD;
        }
        if (xa7.f(zb7Var) != null) {
            Integer numF = xa7.f(zb7Var);
            numF.getClass();
            return numF;
        }
        try {
            lValueOf = Long.valueOf(xa7.i(zb7Var));
        } catch (ua7 unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            try {
                lValueOf2 = Long.valueOf(xa7.i(zb7Var));
            } catch (ua7 unused2) {
            }
            lValueOf2.getClass();
            return lValueOf2;
        }
        if (ddg.p0(zb7Var.d()) == null) {
            return zb7Var.d();
        }
        Double dP0 = ddg.p0(zb7Var.d());
        dP0.getClass();
        return dP0;
    }

    public static final Map F(pb7 pb7Var) {
        Set<Map.Entry> setEntrySet = pb7Var.q.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            String str = (String) entry.getKey();
            Object objE = E((wa7) entry.getValue());
            k3b k3bVar = objE == null ? null : new k3b(str, objE);
            if (k3bVar != null) {
                arrayList.add(k3bVar);
            }
        }
        return jk8.b0(arrayList);
    }

    public static final ArrayList G(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            Object objG = jSONArray.get(i2);
            if (objG instanceof JSONObject) {
                objG = v7h.q0((JSONObject) objG, true);
            } else if (objG instanceof JSONArray) {
                objG = G((JSONArray) objG);
            }
            arrayList.add(objG);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void a(sr9 sr9Var, final de0 de0Var, ge0 ge0Var, qg1 qg1Var, int i2, int i3, final cz2 cz2Var, uu5 uu5Var, final int i4, final int i5) {
        final sr9 sr9Var2;
        int i6;
        ge0 ge0Var2;
        int i7;
        qg1 qg1Var2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        cz2 cz2Var2;
        boolean z;
        final int i13;
        final ge0 ge0Var3;
        final qg1 qg1Var3;
        final int i14;
        f0d f0dVarW;
        sr9 sr9Var3;
        int i15;
        ge0 ge0Var4;
        qg1 qg1Var4;
        int i16;
        int i17;
        uu5Var.k0(-1303174015);
        int i18 = i5 & 1;
        if (i18 != 0) {
            i6 = i4 | 6;
            sr9Var2 = sr9Var;
        } else if ((i4 & 6) == 0) {
            sr9Var2 = sr9Var;
            i6 = (uu5Var.g(sr9Var2) ? 4 : 2) | i4;
        } else {
            sr9Var2 = sr9Var;
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= uu5Var.g(de0Var) ? 32 : 16;
        }
        int i19 = i5 & 4;
        if (i19 == 0) {
            if ((i4 & 384) == 0) {
                ge0Var2 = ge0Var;
                i6 |= uu5Var.g(ge0Var2) ? 256 : 128;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i4 & 3072) == 0) {
                    qg1Var2 = qg1Var;
                    if (uu5Var.g(qg1Var2)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 16;
                if (i9 != 0) {
                    if ((i4 & 24576) == 0) {
                        i10 = i2;
                        if (uu5Var.e(i10)) {
                            i11 = 16384;
                        } else {
                            i11 = 8192;
                        }
                        i6 |= i11;
                    }
                    i12 = i6 | 196608;
                    if ((1572864 & i4) == 0) {
                        cz2Var2 = cz2Var;
                        if (uu5Var.i(cz2Var2)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i12 |= i17;
                    } else {
                        cz2Var2 = cz2Var;
                    }
                    if ((599187 & i12) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (uu5Var.Y(i12 & 1, z)) {
                        if (i18 != 0) {
                            sr9Var3 = pr9.q;
                        } else {
                            sr9Var3 = sr9Var2;
                        }
                        if (i19 != 0) {
                            int i20 = i12;
                            ge0Var4 = jn4.c;
                            i15 = i20;
                        } else {
                            i15 = i12;
                            ge0Var4 = ge0Var2;
                        }
                        if (i7 != 0) {
                            qg1Var4 = xe8.D;
                        } else {
                            qg1Var4 = qg1Var2;
                        }
                        if (i9 != 0) {
                            i16 = Integer.MAX_VALUE;
                        } else {
                            i16 = i10;
                        }
                        b(sr9Var3, de0Var, ge0Var4, qg1Var4, i16, g.H, cz2Var2, uu5Var, (524286 & i15) | ((i15 << 3) & 29360128));
                        sr9Var2 = sr9Var3;
                        i14 = i16;
                        i13 = Integer.MAX_VALUE;
                        qg1Var3 = qg1Var4;
                        ge0Var3 = ge0Var4;
                    } else {
                        uu5Var.b0();
                        i13 = i3;
                        ge0Var3 = ge0Var2;
                        qg1Var3 = qg1Var2;
                        i14 = i10;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: pi5
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                dq4.a(sr9Var2, de0Var, ge0Var3, qg1Var3, i14, i13, cz2Var, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 24576;
                i10 = i2;
                i12 = i6 | 196608;
                if ((1572864 & i4) == 0) {
                    cz2Var2 = cz2Var;
                    if (uu5Var.i(cz2Var2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i12 |= i17;
                } else {
                    cz2Var2 = cz2Var;
                }
                if ((599187 & i12) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i12 & 1, z)) {
                    if (i18 != 0) {
                        sr9Var3 = pr9.q;
                    } else {
                        sr9Var3 = sr9Var2;
                    }
                    if (i19 != 0) {
                        int i21 = i12;
                        ge0Var4 = jn4.c;
                        i15 = i21;
                    } else {
                        i15 = i12;
                        ge0Var4 = ge0Var2;
                    }
                    if (i7 != 0) {
                        qg1Var4 = xe8.D;
                    } else {
                        qg1Var4 = qg1Var2;
                    }
                    if (i9 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i10;
                    }
                    b(sr9Var3, de0Var, ge0Var4, qg1Var4, i16, g.H, cz2Var2, uu5Var, (524286 & i15) | ((i15 << 3) & 29360128));
                    sr9Var2 = sr9Var3;
                    i14 = i16;
                    i13 = Integer.MAX_VALUE;
                    qg1Var3 = qg1Var4;
                    ge0Var3 = ge0Var4;
                } else {
                    uu5Var.b0();
                    i13 = i3;
                    ge0Var3 = ge0Var2;
                    qg1Var3 = qg1Var2;
                    i14 = i10;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: pi5
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            dq4.a(sr9Var2, de0Var, ge0Var3, qg1Var3, i14, i13, cz2Var, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 3072;
            qg1Var2 = qg1Var;
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i4 & 24576) == 0) {
                    i10 = i2;
                    if (uu5Var.e(i10)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i6 |= i11;
                }
                i12 = i6 | 196608;
                if ((1572864 & i4) == 0) {
                    cz2Var2 = cz2Var;
                    if (uu5Var.i(cz2Var2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i12 |= i17;
                } else {
                    cz2Var2 = cz2Var;
                }
                if ((599187 & i12) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i12 & 1, z)) {
                    if (i18 != 0) {
                        sr9Var3 = pr9.q;
                    } else {
                        sr9Var3 = sr9Var2;
                    }
                    if (i19 != 0) {
                        int i22 = i12;
                        ge0Var4 = jn4.c;
                        i15 = i22;
                    } else {
                        i15 = i12;
                        ge0Var4 = ge0Var2;
                    }
                    if (i7 != 0) {
                        qg1Var4 = xe8.D;
                    } else {
                        qg1Var4 = qg1Var2;
                    }
                    if (i9 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i10;
                    }
                    b(sr9Var3, de0Var, ge0Var4, qg1Var4, i16, g.H, cz2Var2, uu5Var, (524286 & i15) | ((i15 << 3) & 29360128));
                    sr9Var2 = sr9Var3;
                    i14 = i16;
                    i13 = Integer.MAX_VALUE;
                    qg1Var3 = qg1Var4;
                    ge0Var3 = ge0Var4;
                } else {
                    uu5Var.b0();
                    i13 = i3;
                    ge0Var3 = ge0Var2;
                    qg1Var3 = qg1Var2;
                    i14 = i10;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: pi5
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            dq4.a(sr9Var2, de0Var, ge0Var3, qg1Var3, i14, i13, cz2Var, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 24576;
            i10 = i2;
            i12 = i6 | 196608;
            if ((1572864 & i4) == 0) {
                cz2Var2 = cz2Var;
                if (uu5Var.i(cz2Var2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i12 |= i17;
            } else {
                cz2Var2 = cz2Var;
            }
            if ((599187 & i12) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i12 & 1, z)) {
                if (i18 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var2;
                }
                if (i19 != 0) {
                    int i23 = i12;
                    ge0Var4 = jn4.c;
                    i15 = i23;
                } else {
                    i15 = i12;
                    ge0Var4 = ge0Var2;
                }
                if (i7 != 0) {
                    qg1Var4 = xe8.D;
                } else {
                    qg1Var4 = qg1Var2;
                }
                if (i9 != 0) {
                    i16 = Integer.MAX_VALUE;
                } else {
                    i16 = i10;
                }
                b(sr9Var3, de0Var, ge0Var4, qg1Var4, i16, g.H, cz2Var2, uu5Var, (524286 & i15) | ((i15 << 3) & 29360128));
                sr9Var2 = sr9Var3;
                i14 = i16;
                i13 = Integer.MAX_VALUE;
                qg1Var3 = qg1Var4;
                ge0Var3 = ge0Var4;
            } else {
                uu5Var.b0();
                i13 = i3;
                ge0Var3 = ge0Var2;
                qg1Var3 = qg1Var2;
                i14 = i10;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: pi5
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        dq4.a(sr9Var2, de0Var, ge0Var3, qg1Var3, i14, i13, cz2Var, (uu5) obj, nal.K(i4 | 1), i5);
                        return woi.a;
                    }
                };
            }
        }
        i6 |= 384;
        ge0Var2 = ge0Var;
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i4 & 3072) == 0) {
                qg1Var2 = qg1Var;
                if (uu5Var.g(qg1Var2)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i4 & 24576) == 0) {
                    i10 = i2;
                    if (uu5Var.e(i10)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i6 |= i11;
                }
                i12 = i6 | 196608;
                if ((1572864 & i4) == 0) {
                    cz2Var2 = cz2Var;
                    if (uu5Var.i(cz2Var2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i12 |= i17;
                } else {
                    cz2Var2 = cz2Var;
                }
                if ((599187 & i12) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i12 & 1, z)) {
                    if (i18 != 0) {
                        sr9Var3 = pr9.q;
                    } else {
                        sr9Var3 = sr9Var2;
                    }
                    if (i19 != 0) {
                        int i24 = i12;
                        ge0Var4 = jn4.c;
                        i15 = i24;
                    } else {
                        i15 = i12;
                        ge0Var4 = ge0Var2;
                    }
                    if (i7 != 0) {
                        qg1Var4 = xe8.D;
                    } else {
                        qg1Var4 = qg1Var2;
                    }
                    if (i9 != 0) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i10;
                    }
                    b(sr9Var3, de0Var, ge0Var4, qg1Var4, i16, g.H, cz2Var2, uu5Var, (524286 & i15) | ((i15 << 3) & 29360128));
                    sr9Var2 = sr9Var3;
                    i14 = i16;
                    i13 = Integer.MAX_VALUE;
                    qg1Var3 = qg1Var4;
                    ge0Var3 = ge0Var4;
                } else {
                    uu5Var.b0();
                    i13 = i3;
                    ge0Var3 = ge0Var2;
                    qg1Var3 = qg1Var2;
                    i14 = i10;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: pi5
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            dq4.a(sr9Var2, de0Var, ge0Var3, qg1Var3, i14, i13, cz2Var, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 24576;
            i10 = i2;
            i12 = i6 | 196608;
            if ((1572864 & i4) == 0) {
                cz2Var2 = cz2Var;
                if (uu5Var.i(cz2Var2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i12 |= i17;
            } else {
                cz2Var2 = cz2Var;
            }
            if ((599187 & i12) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i12 & 1, z)) {
                if (i18 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var2;
                }
                if (i19 != 0) {
                    int i25 = i12;
                    ge0Var4 = jn4.c;
                    i15 = i25;
                } else {
                    i15 = i12;
                    ge0Var4 = ge0Var2;
                }
                if (i7 != 0) {
                    qg1Var4 = xe8.D;
                } else {
                    qg1Var4 = qg1Var2;
                }
                if (i9 != 0) {
                    i16 = Integer.MAX_VALUE;
                } else {
                    i16 = i10;
                }
                b(sr9Var3, de0Var, ge0Var4, qg1Var4, i16, g.H, cz2Var2, uu5Var, (524286 & i15) | ((i15 << 3) & 29360128));
                sr9Var2 = sr9Var3;
                i14 = i16;
                i13 = Integer.MAX_VALUE;
                qg1Var3 = qg1Var4;
                ge0Var3 = ge0Var4;
            } else {
                uu5Var.b0();
                i13 = i3;
                ge0Var3 = ge0Var2;
                qg1Var3 = qg1Var2;
                i14 = i10;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: pi5
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        dq4.a(sr9Var2, de0Var, ge0Var3, qg1Var3, i14, i13, cz2Var, (uu5) obj, nal.K(i4 | 1), i5);
                        return woi.a;
                    }
                };
            }
        }
        i6 |= 3072;
        qg1Var2 = qg1Var;
        i9 = i5 & 16;
        if (i9 != 0) {
            if ((i4 & 24576) == 0) {
                i10 = i2;
                if (uu5Var.e(i10)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i6 |= i11;
            }
            i12 = i6 | 196608;
            if ((1572864 & i4) == 0) {
                cz2Var2 = cz2Var;
                if (uu5Var.i(cz2Var2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i12 |= i17;
            } else {
                cz2Var2 = cz2Var;
            }
            if ((599187 & i12) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i12 & 1, z)) {
                if (i18 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var2;
                }
                if (i19 != 0) {
                    int i26 = i12;
                    ge0Var4 = jn4.c;
                    i15 = i26;
                } else {
                    i15 = i12;
                    ge0Var4 = ge0Var2;
                }
                if (i7 != 0) {
                    qg1Var4 = xe8.D;
                } else {
                    qg1Var4 = qg1Var2;
                }
                if (i9 != 0) {
                    i16 = Integer.MAX_VALUE;
                } else {
                    i16 = i10;
                }
                b(sr9Var3, de0Var, ge0Var4, qg1Var4, i16, g.H, cz2Var2, uu5Var, (524286 & i15) | ((i15 << 3) & 29360128));
                sr9Var2 = sr9Var3;
                i14 = i16;
                i13 = Integer.MAX_VALUE;
                qg1Var3 = qg1Var4;
                ge0Var3 = ge0Var4;
            } else {
                uu5Var.b0();
                i13 = i3;
                ge0Var3 = ge0Var2;
                qg1Var3 = qg1Var2;
                i14 = i10;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: pi5
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        dq4.a(sr9Var2, de0Var, ge0Var3, qg1Var3, i14, i13, cz2Var, (uu5) obj, nal.K(i4 | 1), i5);
                        return woi.a;
                    }
                };
            }
        }
        i6 |= 24576;
        i10 = i2;
        i12 = i6 | 196608;
        if ((1572864 & i4) == 0) {
            cz2Var2 = cz2Var;
            if (uu5Var.i(cz2Var2)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i12 |= i17;
        } else {
            cz2Var2 = cz2Var;
        }
        if ((599187 & i12) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i12 & 1, z)) {
            if (i18 != 0) {
                sr9Var3 = pr9.q;
            } else {
                sr9Var3 = sr9Var2;
            }
            if (i19 != 0) {
                int i27 = i12;
                ge0Var4 = jn4.c;
                i15 = i27;
            } else {
                i15 = i12;
                ge0Var4 = ge0Var2;
            }
            if (i7 != 0) {
                qg1Var4 = xe8.D;
            } else {
                qg1Var4 = qg1Var2;
            }
            if (i9 != 0) {
                i16 = Integer.MAX_VALUE;
            } else {
                i16 = i10;
            }
            b(sr9Var3, de0Var, ge0Var4, qg1Var4, i16, g.H, cz2Var2, uu5Var, (524286 & i15) | ((i15 << 3) & 29360128));
            sr9Var2 = sr9Var3;
            i14 = i16;
            i13 = Integer.MAX_VALUE;
            qg1Var3 = qg1Var4;
            ge0Var3 = ge0Var4;
        } else {
            uu5Var.b0();
            i13 = i3;
            ge0Var3 = ge0Var2;
            qg1Var3 = qg1Var2;
            i14 = i10;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: pi5
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    dq4.a(sr9Var2, de0Var, ge0Var3, qg1Var3, i14, i13, cz2Var, (uu5) obj, nal.K(i4 | 1), i5);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r7v25 */
    public static final void b(sr9 sr9Var, de0 de0Var, ge0 ge0Var, qg1 qg1Var, int i2, g gVar, cz2 cz2Var, uu5 uu5Var, int i3) {
        int i4;
        ?? r7;
        Object obj;
        uu5Var.k0(-1956591841);
        if ((i3 & 6) == 0) {
            i4 = (uu5Var.g(sr9Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= uu5Var.g(de0Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= uu5Var.g(ge0Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= uu5Var.g(qg1Var) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= uu5Var.e(i2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= uu5Var.e(Integer.MAX_VALUE) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i4 |= (2097152 & i3) == 0 ? uu5Var.g(gVar) : uu5Var.i(gVar) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= uu5Var.i(cz2Var) ? 8388608 : 4194304;
        }
        int i5 = i4;
        if (uu5Var.Y(i5 & 1, (i5 & 4793491) != 4793490)) {
            uu5Var.d0();
            if ((i3 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            int i6 = (i5 & 3670016) ^ 1572864;
            boolean z = (i6 > 1048576 && uu5Var.g(gVar)) || (i5 & 1572864) == 1048576;
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (z || objT == obj2) {
                gVar.getClass();
                objT = new ti5();
                uu5Var.t0(objT);
            }
            ti5 ti5Var = (ti5) objT;
            int i7 = ((i5 >> 3) & 65534) | 262144;
            boolean zG = ((((i7 & 14) ^ 6) > 4 && uu5Var.g(de0Var)) || (i7 & 6) == 4) | ((((i7 & 112) ^ 48) > 32 && uu5Var.g(ge0Var)) || (i7 & 48) == 32) | ((((i7 & 896) ^ 384) > 256 && uu5Var.g(qg1Var)) || (i7 & 384) == 256) | ((((i7 & 7168) ^ 3072) > 2048 && uu5Var.e(i2)) || (i7 & 3072) == 2048) | ((((57344 & i7) ^ 24576) > 16384 && uu5Var.e(Integer.MAX_VALUE)) || (i7 & 24576) == 16384) | uu5Var.g(ti5Var);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj2) {
                Object vi5Var = new vi5(de0Var, ge0Var, de0Var.a(), new gh3(qg1Var), ge0Var.a(), i2, ti5Var);
                uu5Var.t0(vi5Var);
                objT2 = vi5Var;
            }
            vi5 vi5Var2 = (vi5) objT2;
            boolean z2 = ((i6 > 1048576 && uu5Var.g(gVar)) || (i5 & 1572864) == 1048576) | ((i5 & 29360128) == 8388608) | ((i5 & 458752) == 131072);
            Object objT3 = uu5Var.T();
            if (z2 || objT3 == obj2) {
                ArrayList arrayList = new ArrayList();
                r7 = 1;
                arrayList.add(new cz2(-1192950673, true, new gm(cz2Var, (byte) 12)));
                gVar.getClass();
                uu5Var.t0(arrayList);
                obj = arrayList;
            } else {
                r7 = 1;
                obj = objT3;
            }
            cz2 cz2Var2 = new cz2(1271844412, r7, new x77((List) obj, r7));
            boolean zG2 = uu5Var.g(vi5Var2);
            Object objT4 = uu5Var.T();
            if (zG2 || objT4 == obj2) {
                objT4 = new k1a(vi5Var2);
                uu5Var.t0(objT4);
            }
            wa9 wa9Var = (wa9) objT4;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9Var);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            fk2.t(0, cz2Var2, uu5Var, true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qi5(sr9Var, de0Var, ge0Var, qg1Var, i2, gVar, cz2Var, i3);
        }
    }

    public static final void c(ued uedVar, uu5 uu5Var, int i2) {
        int i3;
        uu5Var.k0(1642175075);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(uedVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            long jC = wl2.c(0.2f, ted.c(uedVar, uu5Var));
            uu5Var.i0(1877252904);
            w04 w04Var = (w04) uu5Var.k(x13.e);
            e6h e6hVar = hfd.c(hfd.b(uedVar, uu5Var)).a;
            e6hVar.getClass();
            float fN = w04Var.N(e6hVar.a);
            uu5Var.r(false);
            tn1.a(0, uu5Var, v76.w(ttf.h(ttf.f(leg.J0(pr9.q, 0.0f, fN, 0.0f, fN, 5), 1.0f), 1.0f), jC, qt.e));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xk(uedVar, i2, b2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0118  */
    /* JADX WARN: Code duplicated, block: B:103:0x0135  */
    /* JADX WARN: Code duplicated, block: B:106:0x0156  */
    /* JADX WARN: Code duplicated, block: B:107:0x015c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0182  */
    /* JADX WARN: Code duplicated, block: B:112:0x018f  */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0071  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:55:0x008c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00af  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00df  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:97:0x0103 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x0105  */
    public static final void d(h3b h3bVar, String str, sr9 sr9Var, rg1 rg1Var, u73 u73Var, float f2, dm2 dm2Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        rg1 rg1Var2;
        int i5;
        u73 u73Var2;
        int i6;
        int i7;
        float f3;
        int i8;
        int i9;
        dm2 dm2Var2;
        int i10;
        int i11;
        boolean z;
        rg1 rg1Var3;
        u73 u73Var3;
        float f4;
        dm2 dm2Var3;
        f0d f0dVarW;
        rg1 rg1Var4;
        u73 u73Var4;
        float f5;
        dm2 dm2Var4;
        sr9 sr9VarB;
        jy1 jy1Var;
        Object objT;
        boolean z2;
        Object objT2;
        uu5Var.k0(1142754848);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? uu5Var.g(h3bVar) : uu5Var.i(h3bVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        int i12 = i3 & 8;
        if (i12 == 0) {
            if ((i2 & 3072) == 0) {
                rg1Var2 = rg1Var;
                i4 |= uu5Var.g(rg1Var2) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    u73Var2 = u73Var;
                    if (uu5Var.g(u73Var2)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    if ((196608 & i2) == 0) {
                        f3 = f2;
                        if (uu5Var.d(f3)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 64;
                    if (i9 != 0) {
                        if ((1572864 & i2) == 0) {
                            dm2Var2 = dm2Var;
                            if (uu5Var.g(dm2Var2)) {
                                i10 = 1048576;
                            } else {
                                i10 = 524288;
                            }
                            i4 |= i10;
                        }
                        i11 = i4;
                        if ((i4 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (uu5Var.Y(i11 & 1, z)) {
                            if (i12 != 0) {
                                rg1Var4 = xe8.y;
                            } else {
                                rg1Var4 = rg1Var2;
                            }
                            if (i5 != 0) {
                                u73Var4 = s73.b;
                            } else {
                                u73Var4 = u73Var2;
                            }
                            if (i7 != 0) {
                                f5 = 1.0f;
                            } else {
                                f5 = f3;
                            }
                            if (i9 != 0) {
                                dm2Var4 = null;
                            } else {
                                dm2Var4 = dm2Var2;
                            }
                            sr9VarB = pr9.q;
                            jy1Var = a13.a;
                            if (str != null) {
                                uu5Var.i0(1899222916);
                                if ((i11 & 112) == 32) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objT2 = uu5Var.T();
                                if (z2 || objT2 == jy1Var) {
                                    objT2 = new bf6(str, (byte) 4);
                                    uu5Var.t0(objT2);
                                }
                                sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(1899381698);
                                uu5Var.r(false);
                            }
                            sr9 sr9VarK0 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                            objT = uu5Var.T();
                            if (objT == jy1Var) {
                                objT = ou.g;
                                uu5Var.t0(objT);
                            }
                            wa9 wa9Var = (wa9) objT;
                            int iHashCode = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK0);
                            scb scbVarM = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, wa9Var);
                            tl8.P(akd.x, uu5Var, scbVarM);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF0);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                            uu5Var.r(true);
                            f4 = f5;
                            dm2Var3 = dm2Var4;
                            rg1Var3 = rg1Var4;
                            u73Var3 = u73Var4;
                        } else {
                            uu5Var.b0();
                            rg1Var3 = rg1Var2;
                            u73Var3 = u73Var2;
                            f4 = f3;
                            dm2Var3 = dm2Var2;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
                        }
                    }
                    i4 |= 1572864;
                    dm2Var2 = dm2Var;
                    i11 = i4;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (uu5Var.Y(i11 & 1, z)) {
                        if (i12 != 0) {
                            rg1Var4 = xe8.y;
                        } else {
                            rg1Var4 = rg1Var2;
                        }
                        if (i5 != 0) {
                            u73Var4 = s73.b;
                        } else {
                            u73Var4 = u73Var2;
                        }
                        if (i7 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i9 != 0) {
                            dm2Var4 = null;
                        } else {
                            dm2Var4 = dm2Var2;
                        }
                        sr9VarB = pr9.q;
                        jy1Var = a13.a;
                        if (str != null) {
                            uu5Var.i0(1899222916);
                            if ((i11 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objT2 = uu5Var.T();
                            if (z2) {
                                objT2 = new bf6(str, (byte) 4);
                                uu5Var.t0(objT2);
                            } else {
                                objT2 = new bf6(str, (byte) 4);
                                uu5Var.t0(objT2);
                            }
                            sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(1899381698);
                            uu5Var.r(false);
                        }
                        sr9 sr9VarK1 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                        objT = uu5Var.T();
                        if (objT == jy1Var) {
                            objT = ou.g;
                            uu5Var.t0(objT);
                        }
                        wa9 wa9Var2 = (wa9) objT;
                        int iHashCode2 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarK1);
                        scb scbVarM2 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, wa9Var2);
                        tl8.P(akd.x, uu5Var, scbVarM2);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF1);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
                        uu5Var.r(true);
                        f4 = f5;
                        dm2Var3 = dm2Var4;
                        rg1Var3 = rg1Var4;
                        u73Var3 = u73Var4;
                    } else {
                        uu5Var.b0();
                        rg1Var3 = rg1Var2;
                        u73Var3 = u73Var2;
                        f4 = f3;
                        dm2Var3 = dm2Var2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
                    }
                }
                i4 |= 196608;
                f3 = f2;
                i9 = i3 & 64;
                if (i9 != 0) {
                    if ((1572864 & i2) == 0) {
                        dm2Var2 = dm2Var;
                        if (uu5Var.g(dm2Var2)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                    i11 = i4;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (uu5Var.Y(i11 & 1, z)) {
                        if (i12 != 0) {
                            rg1Var4 = xe8.y;
                        } else {
                            rg1Var4 = rg1Var2;
                        }
                        if (i5 != 0) {
                            u73Var4 = s73.b;
                        } else {
                            u73Var4 = u73Var2;
                        }
                        if (i7 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i9 != 0) {
                            dm2Var4 = null;
                        } else {
                            dm2Var4 = dm2Var2;
                        }
                        sr9VarB = pr9.q;
                        jy1Var = a13.a;
                        if (str != null) {
                            uu5Var.i0(1899222916);
                            if ((i11 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objT2 = uu5Var.T();
                            if (z2) {
                                objT2 = new bf6(str, (byte) 4);
                                uu5Var.t0(objT2);
                            } else {
                                objT2 = new bf6(str, (byte) 4);
                                uu5Var.t0(objT2);
                            }
                            sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(1899381698);
                            uu5Var.r(false);
                        }
                        sr9 sr9VarK2 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                        objT = uu5Var.T();
                        if (objT == jy1Var) {
                            objT = ou.g;
                            uu5Var.t0(objT);
                        }
                        wa9 wa9Var3 = (wa9) objT;
                        int iHashCode3 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarK2);
                        scb scbVarM3 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, wa9Var3);
                        tl8.P(akd.x, uu5Var, scbVarM3);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF2);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode3));
                        uu5Var.r(true);
                        f4 = f5;
                        dm2Var3 = dm2Var4;
                        rg1Var3 = rg1Var4;
                        u73Var3 = u73Var4;
                    } else {
                        uu5Var.b0();
                        rg1Var3 = rg1Var2;
                        u73Var3 = u73Var2;
                        f4 = f3;
                        dm2Var3 = dm2Var2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
                    }
                }
                i4 |= 1572864;
                dm2Var2 = dm2Var;
                i11 = i4;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i11 & 1, z)) {
                    if (i12 != 0) {
                        rg1Var4 = xe8.y;
                    } else {
                        rg1Var4 = rg1Var2;
                    }
                    if (i5 != 0) {
                        u73Var4 = s73.b;
                    } else {
                        u73Var4 = u73Var2;
                    }
                    if (i7 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i9 != 0) {
                        dm2Var4 = null;
                    } else {
                        dm2Var4 = dm2Var2;
                    }
                    sr9VarB = pr9.q;
                    jy1Var = a13.a;
                    if (str != null) {
                        uu5Var.i0(1899222916);
                        if ((i11 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objT2 = uu5Var.T();
                        if (z2) {
                            objT2 = new bf6(str, (byte) 4);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new bf6(str, (byte) 4);
                            uu5Var.t0(objT2);
                        }
                        sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1899381698);
                        uu5Var.r(false);
                    }
                    sr9 sr9VarK3 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                    objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = ou.g;
                        uu5Var.t0(objT);
                    }
                    wa9 wa9Var4 = (wa9) objT;
                    int iHashCode4 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarK3);
                    scb scbVarM4 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9Var4);
                    tl8.P(akd.x, uu5Var, scbVarM4);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF3);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode4));
                    uu5Var.r(true);
                    f4 = f5;
                    dm2Var3 = dm2Var4;
                    rg1Var3 = rg1Var4;
                    u73Var3 = u73Var4;
                } else {
                    uu5Var.b0();
                    rg1Var3 = rg1Var2;
                    u73Var3 = u73Var2;
                    f4 = f3;
                    dm2Var3 = dm2Var2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
                }
            }
            i4 |= 24576;
            u73Var2 = u73Var;
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    f3 = f2;
                    if (uu5Var.d(f3)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    if ((1572864 & i2) == 0) {
                        dm2Var2 = dm2Var;
                        if (uu5Var.g(dm2Var2)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                    i11 = i4;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (uu5Var.Y(i11 & 1, z)) {
                        if (i12 != 0) {
                            rg1Var4 = xe8.y;
                        } else {
                            rg1Var4 = rg1Var2;
                        }
                        if (i5 != 0) {
                            u73Var4 = s73.b;
                        } else {
                            u73Var4 = u73Var2;
                        }
                        if (i7 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i9 != 0) {
                            dm2Var4 = null;
                        } else {
                            dm2Var4 = dm2Var2;
                        }
                        sr9VarB = pr9.q;
                        jy1Var = a13.a;
                        if (str != null) {
                            uu5Var.i0(1899222916);
                            if ((i11 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objT2 = uu5Var.T();
                            if (z2) {
                                objT2 = new bf6(str, (byte) 4);
                                uu5Var.t0(objT2);
                            } else {
                                objT2 = new bf6(str, (byte) 4);
                                uu5Var.t0(objT2);
                            }
                            sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(1899381698);
                            uu5Var.r(false);
                        }
                        sr9 sr9VarK4 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                        objT = uu5Var.T();
                        if (objT == jy1Var) {
                            objT = ou.g;
                            uu5Var.t0(objT);
                        }
                        wa9 wa9Var5 = (wa9) objT;
                        int iHashCode5 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarK4);
                        scb scbVarM5 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, wa9Var5);
                        tl8.P(akd.x, uu5Var, scbVarM5);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF4);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode5));
                        uu5Var.r(true);
                        f4 = f5;
                        dm2Var3 = dm2Var4;
                        rg1Var3 = rg1Var4;
                        u73Var3 = u73Var4;
                    } else {
                        uu5Var.b0();
                        rg1Var3 = rg1Var2;
                        u73Var3 = u73Var2;
                        f4 = f3;
                        dm2Var3 = dm2Var2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
                    }
                }
                i4 |= 1572864;
                dm2Var2 = dm2Var;
                i11 = i4;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i11 & 1, z)) {
                    if (i12 != 0) {
                        rg1Var4 = xe8.y;
                    } else {
                        rg1Var4 = rg1Var2;
                    }
                    if (i5 != 0) {
                        u73Var4 = s73.b;
                    } else {
                        u73Var4 = u73Var2;
                    }
                    if (i7 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i9 != 0) {
                        dm2Var4 = null;
                    } else {
                        dm2Var4 = dm2Var2;
                    }
                    sr9VarB = pr9.q;
                    jy1Var = a13.a;
                    if (str != null) {
                        uu5Var.i0(1899222916);
                        if ((i11 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objT2 = uu5Var.T();
                        if (z2) {
                            objT2 = new bf6(str, (byte) 4);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new bf6(str, (byte) 4);
                            uu5Var.t0(objT2);
                        }
                        sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1899381698);
                        uu5Var.r(false);
                    }
                    sr9 sr9VarK5 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                    objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = ou.g;
                        uu5Var.t0(objT);
                    }
                    wa9 wa9Var6 = (wa9) objT;
                    int iHashCode6 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF5 = v7h.f0(uu5Var, sr9VarK5);
                    scb scbVarM6 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9Var6);
                    tl8.P(akd.x, uu5Var, scbVarM6);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF5);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode6));
                    uu5Var.r(true);
                    f4 = f5;
                    dm2Var3 = dm2Var4;
                    rg1Var3 = rg1Var4;
                    u73Var3 = u73Var4;
                } else {
                    uu5Var.b0();
                    rg1Var3 = rg1Var2;
                    u73Var3 = u73Var2;
                    f4 = f3;
                    dm2Var3 = dm2Var2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
                }
            }
            i4 |= 196608;
            f3 = f2;
            i9 = i3 & 64;
            if (i9 != 0) {
                if ((1572864 & i2) == 0) {
                    dm2Var2 = dm2Var;
                    if (uu5Var.g(dm2Var2)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
                i11 = i4;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i11 & 1, z)) {
                    if (i12 != 0) {
                        rg1Var4 = xe8.y;
                    } else {
                        rg1Var4 = rg1Var2;
                    }
                    if (i5 != 0) {
                        u73Var4 = s73.b;
                    } else {
                        u73Var4 = u73Var2;
                    }
                    if (i7 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i9 != 0) {
                        dm2Var4 = null;
                    } else {
                        dm2Var4 = dm2Var2;
                    }
                    sr9VarB = pr9.q;
                    jy1Var = a13.a;
                    if (str != null) {
                        uu5Var.i0(1899222916);
                        if ((i11 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objT2 = uu5Var.T();
                        if (z2) {
                            objT2 = new bf6(str, (byte) 4);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new bf6(str, (byte) 4);
                            uu5Var.t0(objT2);
                        }
                        sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1899381698);
                        uu5Var.r(false);
                    }
                    sr9 sr9VarK6 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                    objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = ou.g;
                        uu5Var.t0(objT);
                    }
                    wa9 wa9Var7 = (wa9) objT;
                    int iHashCode7 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF6 = v7h.f0(uu5Var, sr9VarK6);
                    scb scbVarM7 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9Var7);
                    tl8.P(akd.x, uu5Var, scbVarM7);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF6);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode7));
                    uu5Var.r(true);
                    f4 = f5;
                    dm2Var3 = dm2Var4;
                    rg1Var3 = rg1Var4;
                    u73Var3 = u73Var4;
                } else {
                    uu5Var.b0();
                    rg1Var3 = rg1Var2;
                    u73Var3 = u73Var2;
                    f4 = f3;
                    dm2Var3 = dm2Var2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
                }
            }
            i4 |= 1572864;
            dm2Var2 = dm2Var;
            i11 = i4;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i11 & 1, z)) {
                if (i12 != 0) {
                    rg1Var4 = xe8.y;
                } else {
                    rg1Var4 = rg1Var2;
                }
                if (i5 != 0) {
                    u73Var4 = s73.b;
                } else {
                    u73Var4 = u73Var2;
                }
                if (i7 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (i9 != 0) {
                    dm2Var4 = null;
                } else {
                    dm2Var4 = dm2Var2;
                }
                sr9VarB = pr9.q;
                jy1Var = a13.a;
                if (str != null) {
                    uu5Var.i0(1899222916);
                    if ((i11 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objT2 = uu5Var.T();
                    if (z2) {
                        objT2 = new bf6(str, (byte) 4);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new bf6(str, (byte) 4);
                        uu5Var.t0(objT2);
                    }
                    sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1899381698);
                    uu5Var.r(false);
                }
                sr9 sr9VarK7 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                objT = uu5Var.T();
                if (objT == jy1Var) {
                    objT = ou.g;
                    uu5Var.t0(objT);
                }
                wa9 wa9Var8 = (wa9) objT;
                int iHashCode8 = Long.hashCode(uu5Var.U);
                sr9 sr9VarF7 = v7h.f0(uu5Var, sr9VarK7);
                scb scbVarM8 = uu5Var.m();
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9Var8);
                tl8.P(akd.x, uu5Var, scbVarM8);
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF7);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode8));
                uu5Var.r(true);
                f4 = f5;
                dm2Var3 = dm2Var4;
                rg1Var3 = rg1Var4;
                u73Var3 = u73Var4;
            } else {
                uu5Var.b0();
                rg1Var3 = rg1Var2;
                u73Var3 = u73Var2;
                f4 = f3;
                dm2Var3 = dm2Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
            }
        }
        i4 |= 3072;
        rg1Var2 = rg1Var;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i2 & 24576) == 0) {
                u73Var2 = u73Var;
                if (uu5Var.g(u73Var2)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    f3 = f2;
                    if (uu5Var.d(f3)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    if ((1572864 & i2) == 0) {
                        dm2Var2 = dm2Var;
                        if (uu5Var.g(dm2Var2)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                    i11 = i4;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (uu5Var.Y(i11 & 1, z)) {
                        if (i12 != 0) {
                            rg1Var4 = xe8.y;
                        } else {
                            rg1Var4 = rg1Var2;
                        }
                        if (i5 != 0) {
                            u73Var4 = s73.b;
                        } else {
                            u73Var4 = u73Var2;
                        }
                        if (i7 != 0) {
                            f5 = 1.0f;
                        } else {
                            f5 = f3;
                        }
                        if (i9 != 0) {
                            dm2Var4 = null;
                        } else {
                            dm2Var4 = dm2Var2;
                        }
                        sr9VarB = pr9.q;
                        jy1Var = a13.a;
                        if (str != null) {
                            uu5Var.i0(1899222916);
                            if ((i11 & 112) == 32) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objT2 = uu5Var.T();
                            if (z2) {
                                objT2 = new bf6(str, (byte) 4);
                                uu5Var.t0(objT2);
                            } else {
                                objT2 = new bf6(str, (byte) 4);
                                uu5Var.t0(objT2);
                            }
                            sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(1899381698);
                            uu5Var.r(false);
                        }
                        sr9 sr9VarK8 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                        objT = uu5Var.T();
                        if (objT == jy1Var) {
                            objT = ou.g;
                            uu5Var.t0(objT);
                        }
                        wa9 wa9Var9 = (wa9) objT;
                        int iHashCode9 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF8 = v7h.f0(uu5Var, sr9VarK8);
                        scb scbVarM9 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, wa9Var9);
                        tl8.P(akd.x, uu5Var, scbVarM9);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF8);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode9));
                        uu5Var.r(true);
                        f4 = f5;
                        dm2Var3 = dm2Var4;
                        rg1Var3 = rg1Var4;
                        u73Var3 = u73Var4;
                    } else {
                        uu5Var.b0();
                        rg1Var3 = rg1Var2;
                        u73Var3 = u73Var2;
                        f4 = f3;
                        dm2Var3 = dm2Var2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
                    }
                }
                i4 |= 1572864;
                dm2Var2 = dm2Var;
                i11 = i4;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i11 & 1, z)) {
                    if (i12 != 0) {
                        rg1Var4 = xe8.y;
                    } else {
                        rg1Var4 = rg1Var2;
                    }
                    if (i5 != 0) {
                        u73Var4 = s73.b;
                    } else {
                        u73Var4 = u73Var2;
                    }
                    if (i7 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i9 != 0) {
                        dm2Var4 = null;
                    } else {
                        dm2Var4 = dm2Var2;
                    }
                    sr9VarB = pr9.q;
                    jy1Var = a13.a;
                    if (str != null) {
                        uu5Var.i0(1899222916);
                        if ((i11 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objT2 = uu5Var.T();
                        if (z2) {
                            objT2 = new bf6(str, (byte) 4);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new bf6(str, (byte) 4);
                            uu5Var.t0(objT2);
                        }
                        sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1899381698);
                        uu5Var.r(false);
                    }
                    sr9 sr9VarK9 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                    objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = ou.g;
                        uu5Var.t0(objT);
                    }
                    wa9 wa9Var10 = (wa9) objT;
                    int iHashCode10 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF9 = v7h.f0(uu5Var, sr9VarK9);
                    scb scbVarM10 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9Var10);
                    tl8.P(akd.x, uu5Var, scbVarM10);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF9);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode10));
                    uu5Var.r(true);
                    f4 = f5;
                    dm2Var3 = dm2Var4;
                    rg1Var3 = rg1Var4;
                    u73Var3 = u73Var4;
                } else {
                    uu5Var.b0();
                    rg1Var3 = rg1Var2;
                    u73Var3 = u73Var2;
                    f4 = f3;
                    dm2Var3 = dm2Var2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
                }
            }
            i4 |= 196608;
            f3 = f2;
            i9 = i3 & 64;
            if (i9 != 0) {
                if ((1572864 & i2) == 0) {
                    dm2Var2 = dm2Var;
                    if (uu5Var.g(dm2Var2)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
                i11 = i4;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i11 & 1, z)) {
                    if (i12 != 0) {
                        rg1Var4 = xe8.y;
                    } else {
                        rg1Var4 = rg1Var2;
                    }
                    if (i5 != 0) {
                        u73Var4 = s73.b;
                    } else {
                        u73Var4 = u73Var2;
                    }
                    if (i7 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i9 != 0) {
                        dm2Var4 = null;
                    } else {
                        dm2Var4 = dm2Var2;
                    }
                    sr9VarB = pr9.q;
                    jy1Var = a13.a;
                    if (str != null) {
                        uu5Var.i0(1899222916);
                        if ((i11 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objT2 = uu5Var.T();
                        if (z2) {
                            objT2 = new bf6(str, (byte) 4);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new bf6(str, (byte) 4);
                            uu5Var.t0(objT2);
                        }
                        sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1899381698);
                        uu5Var.r(false);
                    }
                    sr9 sr9VarK10 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                    objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = ou.g;
                        uu5Var.t0(objT);
                    }
                    wa9 wa9Var11 = (wa9) objT;
                    int iHashCode11 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF10 = v7h.f0(uu5Var, sr9VarK10);
                    scb scbVarM11 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9Var11);
                    tl8.P(akd.x, uu5Var, scbVarM11);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF10);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11));
                    uu5Var.r(true);
                    f4 = f5;
                    dm2Var3 = dm2Var4;
                    rg1Var3 = rg1Var4;
                    u73Var3 = u73Var4;
                } else {
                    uu5Var.b0();
                    rg1Var3 = rg1Var2;
                    u73Var3 = u73Var2;
                    f4 = f3;
                    dm2Var3 = dm2Var2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
                }
            }
            i4 |= 1572864;
            dm2Var2 = dm2Var;
            i11 = i4;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i11 & 1, z)) {
                if (i12 != 0) {
                    rg1Var4 = xe8.y;
                } else {
                    rg1Var4 = rg1Var2;
                }
                if (i5 != 0) {
                    u73Var4 = s73.b;
                } else {
                    u73Var4 = u73Var2;
                }
                if (i7 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (i9 != 0) {
                    dm2Var4 = null;
                } else {
                    dm2Var4 = dm2Var2;
                }
                sr9VarB = pr9.q;
                jy1Var = a13.a;
                if (str != null) {
                    uu5Var.i0(1899222916);
                    if ((i11 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objT2 = uu5Var.T();
                    if (z2) {
                        objT2 = new bf6(str, (byte) 4);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new bf6(str, (byte) 4);
                        uu5Var.t0(objT2);
                    }
                    sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1899381698);
                    uu5Var.r(false);
                }
                sr9 sr9VarK11 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                objT = uu5Var.T();
                if (objT == jy1Var) {
                    objT = ou.g;
                    uu5Var.t0(objT);
                }
                wa9 wa9Var12 = (wa9) objT;
                int iHashCode12 = Long.hashCode(uu5Var.U);
                sr9 sr9VarF11 = v7h.f0(uu5Var, sr9VarK11);
                scb scbVarM12 = uu5Var.m();
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9Var12);
                tl8.P(akd.x, uu5Var, scbVarM12);
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF11);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode12));
                uu5Var.r(true);
                f4 = f5;
                dm2Var3 = dm2Var4;
                rg1Var3 = rg1Var4;
                u73Var3 = u73Var4;
            } else {
                uu5Var.b0();
                rg1Var3 = rg1Var2;
                u73Var3 = u73Var2;
                f4 = f3;
                dm2Var3 = dm2Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
            }
        }
        i4 |= 24576;
        u73Var2 = u73Var;
        i7 = i3 & 32;
        if (i7 != 0) {
            if ((196608 & i2) == 0) {
                f3 = f2;
                if (uu5Var.d(f3)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                if ((1572864 & i2) == 0) {
                    dm2Var2 = dm2Var;
                    if (uu5Var.g(dm2Var2)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
                i11 = i4;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i11 & 1, z)) {
                    if (i12 != 0) {
                        rg1Var4 = xe8.y;
                    } else {
                        rg1Var4 = rg1Var2;
                    }
                    if (i5 != 0) {
                        u73Var4 = s73.b;
                    } else {
                        u73Var4 = u73Var2;
                    }
                    if (i7 != 0) {
                        f5 = 1.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i9 != 0) {
                        dm2Var4 = null;
                    } else {
                        dm2Var4 = dm2Var2;
                    }
                    sr9VarB = pr9.q;
                    jy1Var = a13.a;
                    if (str != null) {
                        uu5Var.i0(1899222916);
                        if ((i11 & 112) == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objT2 = uu5Var.T();
                        if (z2) {
                            objT2 = new bf6(str, (byte) 4);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new bf6(str, (byte) 4);
                            uu5Var.t0(objT2);
                        }
                        sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1899381698);
                        uu5Var.r(false);
                    }
                    sr9 sr9VarK12 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                    objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = ou.g;
                        uu5Var.t0(objT);
                    }
                    wa9 wa9Var13 = (wa9) objT;
                    int iHashCode13 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF12 = v7h.f0(uu5Var, sr9VarK12);
                    scb scbVarM13 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9Var13);
                    tl8.P(akd.x, uu5Var, scbVarM13);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF12);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode13));
                    uu5Var.r(true);
                    f4 = f5;
                    dm2Var3 = dm2Var4;
                    rg1Var3 = rg1Var4;
                    u73Var3 = u73Var4;
                } else {
                    uu5Var.b0();
                    rg1Var3 = rg1Var2;
                    u73Var3 = u73Var2;
                    f4 = f3;
                    dm2Var3 = dm2Var2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
                }
            }
            i4 |= 1572864;
            dm2Var2 = dm2Var;
            i11 = i4;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i11 & 1, z)) {
                if (i12 != 0) {
                    rg1Var4 = xe8.y;
                } else {
                    rg1Var4 = rg1Var2;
                }
                if (i5 != 0) {
                    u73Var4 = s73.b;
                } else {
                    u73Var4 = u73Var2;
                }
                if (i7 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (i9 != 0) {
                    dm2Var4 = null;
                } else {
                    dm2Var4 = dm2Var2;
                }
                sr9VarB = pr9.q;
                jy1Var = a13.a;
                if (str != null) {
                    uu5Var.i0(1899222916);
                    if ((i11 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objT2 = uu5Var.T();
                    if (z2) {
                        objT2 = new bf6(str, (byte) 4);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new bf6(str, (byte) 4);
                        uu5Var.t0(objT2);
                    }
                    sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1899381698);
                    uu5Var.r(false);
                }
                sr9 sr9VarK13 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                objT = uu5Var.T();
                if (objT == jy1Var) {
                    objT = ou.g;
                    uu5Var.t0(objT);
                }
                wa9 wa9Var14 = (wa9) objT;
                int iHashCode14 = Long.hashCode(uu5Var.U);
                sr9 sr9VarF13 = v7h.f0(uu5Var, sr9VarK13);
                scb scbVarM14 = uu5Var.m();
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9Var14);
                tl8.P(akd.x, uu5Var, scbVarM14);
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF13);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode14));
                uu5Var.r(true);
                f4 = f5;
                dm2Var3 = dm2Var4;
                rg1Var3 = rg1Var4;
                u73Var3 = u73Var4;
            } else {
                uu5Var.b0();
                rg1Var3 = rg1Var2;
                u73Var3 = u73Var2;
                f4 = f3;
                dm2Var3 = dm2Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
            }
        }
        i4 |= 196608;
        f3 = f2;
        i9 = i3 & 64;
        if (i9 != 0) {
            if ((1572864 & i2) == 0) {
                dm2Var2 = dm2Var;
                if (uu5Var.g(dm2Var2)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i4 |= i10;
            }
            i11 = i4;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i11 & 1, z)) {
                if (i12 != 0) {
                    rg1Var4 = xe8.y;
                } else {
                    rg1Var4 = rg1Var2;
                }
                if (i5 != 0) {
                    u73Var4 = s73.b;
                } else {
                    u73Var4 = u73Var2;
                }
                if (i7 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (i9 != 0) {
                    dm2Var4 = null;
                } else {
                    dm2Var4 = dm2Var2;
                }
                sr9VarB = pr9.q;
                jy1Var = a13.a;
                if (str != null) {
                    uu5Var.i0(1899222916);
                    if ((i11 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objT2 = uu5Var.T();
                    if (z2) {
                        objT2 = new bf6(str, (byte) 4);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new bf6(str, (byte) 4);
                        uu5Var.t0(objT2);
                    }
                    sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1899381698);
                    uu5Var.r(false);
                }
                sr9 sr9VarK14 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
                objT = uu5Var.T();
                if (objT == jy1Var) {
                    objT = ou.g;
                    uu5Var.t0(objT);
                }
                wa9 wa9Var15 = (wa9) objT;
                int iHashCode15 = Long.hashCode(uu5Var.U);
                sr9 sr9VarF14 = v7h.f0(uu5Var, sr9VarK14);
                scb scbVarM15 = uu5Var.m();
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9Var15);
                tl8.P(akd.x, uu5Var, scbVarM15);
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF14);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode15));
                uu5Var.r(true);
                f4 = f5;
                dm2Var3 = dm2Var4;
                rg1Var3 = rg1Var4;
                u73Var3 = u73Var4;
            } else {
                uu5Var.b0();
                rg1Var3 = rg1Var2;
                u73Var3 = u73Var2;
                f4 = f3;
                dm2Var3 = dm2Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
            }
        }
        i4 |= 1572864;
        dm2Var2 = dm2Var;
        i11 = i4;
        if ((i4 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i11 & 1, z)) {
            if (i12 != 0) {
                rg1Var4 = xe8.y;
            } else {
                rg1Var4 = rg1Var2;
            }
            if (i5 != 0) {
                u73Var4 = s73.b;
            } else {
                u73Var4 = u73Var2;
            }
            if (i7 != 0) {
                f5 = 1.0f;
            } else {
                f5 = f3;
            }
            if (i9 != 0) {
                dm2Var4 = null;
            } else {
                dm2Var4 = dm2Var2;
            }
            sr9VarB = pr9.q;
            jy1Var = a13.a;
            if (str != null) {
                uu5Var.i0(1899222916);
                if ((i11 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objT2 = uu5Var.T();
                if (z2) {
                    objT2 = new bf6(str, (byte) 4);
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new bf6(str, (byte) 4);
                    uu5Var.t0(objT2);
                }
                sr9VarB = a8e.b(sr9VarB, false, (gt5) objT2);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1899381698);
                uu5Var.r(false);
            }
            sr9 sr9VarK15 = v7h.k0(dtk.h(sr9Var.K(sr9VarB)), h3bVar, rg1Var4, u73Var4, f5, dm2Var4, 2);
            objT = uu5Var.T();
            if (objT == jy1Var) {
                objT = ou.g;
                uu5Var.t0(objT);
            }
            wa9 wa9Var16 = (wa9) objT;
            int iHashCode16 = Long.hashCode(uu5Var.U);
            sr9 sr9VarF15 = v7h.f0(uu5Var, sr9VarK15);
            scb scbVarM16 = uu5Var.m();
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9Var16);
            tl8.P(akd.x, uu5Var, scbVarM16);
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF15);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode16));
            uu5Var.r(true);
            f4 = f5;
            dm2Var3 = dm2Var4;
            rg1Var3 = rg1Var4;
            u73Var3 = u73Var4;
        } else {
            uu5Var.b0();
            rg1Var3 = rg1Var2;
            u73Var3 = u73Var2;
            f4 = f3;
            dm2Var3 = dm2Var2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yu6(h3bVar, str, sr9Var, rg1Var3, u73Var3, f4, dm2Var3, i2, i3);
        }
    }

    public static final void e(rt6 rt6Var, sr9 sr9Var, rg1 rg1Var, u73 u73Var, vm2 vm2Var, uu5 uu5Var, int i2, int i3) {
        if ((i3 & 8) != 0) {
            rg1Var = xe8.y;
        }
        rg1 rg1Var2 = rg1Var;
        if ((i3 & 64) != 0) {
            vm2Var = null;
        }
        vm2 vm2Var2 = vm2Var;
        boolean z = true;
        int i4 = (i3 & 128) != 0 ? 1 : 3;
        if ((((i2 & 14) ^ 6) <= 4 || !uu5Var.g(rt6Var)) && (i2 & 6) != 4) {
            z = false;
        }
        Object objT = uu5Var.T();
        if (z || objT == a13.a) {
            objT = e9e.a(rt6Var, i4);
            uu5Var.t0(objT);
        }
        d((vi1) objT, null, sr9Var, rg1Var2, u73Var, 1.0f, vm2Var2, uu5Var, 8 | (i2 & 112) | (i2 & 896) | (i2 & 7168) | (57344 & i2) | (458752 & i2) | (3670016 & i2), 0);
    }

    public static final String f(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        sb.append(": ".concat(str));
        return sb.toString();
    }

    public static final String g(int i2, String str, boolean z) {
        if (z) {
            String string = str != null ? xcg.y1(str).toString() : null;
            return string == null ? "" : string;
        }
        if (i2 == 429 || i2 >= 500) {
            return null;
        }
        return "";
    }

    public static void h(mb5 mb5Var, p6b p6bVar) {
        if (mb5Var.p(p6bVar)) {
            return;
        }
        try {
            mb5Var.B(p6bVar, false).close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static String i(CharsetDecoder charsetDecoder, m1g m1gVar) {
        String strR0;
        StringBuilder sb = new StringBuilder((int) Math.min(2147483647L, m1gVar.b().u));
        m1gVar.request(2147483647L);
        long jMin = Math.min(m1gVar.b().u, 2147483647L);
        Charset charset = charsetDecoder.charset();
        charset.getClass();
        if (charset.equals(g52.a)) {
            m1gVar.a0(jMin);
            strR0 = sqh.g(m1gVar.b(), jMin);
        } else {
            Charset charset2 = charsetDecoder.charset();
            charset2.getClass();
            m1gVar.a0(jMin);
            strR0 = c6e.r0(m1gVar.b(), jMin, charset2);
        }
        sb.append((CharSequence) strR0);
        return sb.toString();
    }

    public static final void j(mb5 mb5Var, p6b p6bVar) throws IOException {
        try {
            IOException iOException = null;
            for (p6b p6bVar2 : mb5Var.r(p6bVar)) {
                try {
                    if (mb5Var.w(p6bVar2).c) {
                        j(mb5Var, p6bVar2);
                    }
                    mb5Var.l(p6bVar2);
                } catch (IOException e2) {
                    if (iOException == null) {
                        iOException = e2;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final ep1 k(CharsetEncoder charsetEncoder, CharSequence charSequence, int i2, int i3) throws CharacterCodingException {
        ep1 ep1Var = new ep1();
        if (i2 < i3) {
            do {
                byte[] bArrS = d26.s(charsetEncoder, charSequence, i2, i3);
                ep1Var.y(bArrS.length, bArrS);
                int length = bArrS.length;
                if (length < 0) {
                    ds.r("Check failed.");
                    return null;
                }
                i2 += length;
            } while (i2 < i3);
        }
        return ep1Var;
    }

    public static final boolean l(int i2, int i3) {
        return i2 == i3;
    }

    public static final String m(String str) {
        str.getClass();
        try {
            gu3 gu3Var = gu3.a;
            ea8 ea8VarA = gu3.a(str, null);
            return ea8VarA == null ? str : gu3.h(ea8VarA, gu3.v());
        } catch (Exception unused) {
            return xcg.u1(str, "T");
        }
    }

    public static final String n(zs6 zs6Var) {
        zs6Var.getClass();
        int iOrdinal = zs6Var.ordinal();
        if (iOrdinal == 2) {
            return "imdb";
        }
        if (iOrdinal == 3) {
            return "tmdb";
        }
        if (iOrdinal != 4) {
            return null;
        }
        return "tvdb";
    }

    public static final jw6 o() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.FilterList", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(10.0f, 18.0f);
        q6bVar.g(4.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(-4.0f);
        q6bVar.o(2.0f);
        q6bVar.c();
        q6bVar.j(3.0f, 6.0f);
        q6bVar.o(2.0f);
        q6bVar.g(18.0f);
        cg5.x(q6bVar, 21.0f, 6.0f, 3.0f, 6.0f);
        cg5.B(q6bVar, 6.0f, 13.0f, 12.0f, -2.0f);
        ee6.o(q6bVar, 6.0f, 11.0f, 2.0f);
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static final int p(e75 e75Var) {
        e75Var.getClass();
        int iOrdinal = e75Var.ordinal();
        if (iOrdinal == 0) {
            return R.string.list_detail_sort_rank;
        }
        if (iOrdinal == 1) {
            return R.string.list_detail_sort_date_added;
        }
        if (iOrdinal == 2) {
            return R.string.list_detail_sort_title;
        }
        if (iOrdinal == 3) {
            return R.string.list_detail_sort_rating;
        }
        if (iOrdinal == 4) {
            return R.string.list_detail_sort_year;
        }
        if (iOrdinal == 5) {
            return R.string.sort_runtime;
        }
        qp3.c();
        return 0;
    }

    public static z25 q() {
        return z25.c;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0080 A[Catch: all -> 0x00ae, TryCatch #4 {all -> 0x00ae, blocks: (B:12:0x002d, B:25:0x0078, B:27:0x0080, B:28:0x008b, B:35:0x009b, B:22:0x0067, B:37:0x009e, B:39:0x00a3, B:40:0x00a4, B:21:0x0061, B:29:0x008c, B:31:0x0092), top: B:59:0x0021, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0092 A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #1 {, blocks: (B:29:0x008c, B:31:0x0092), top: B:57:0x008c, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e A[Catch: all -> 0x00ae, TryCatch #4 {all -> 0x00ae, blocks: (B:12:0x002d, B:25:0x0078, B:27:0x0080, B:28:0x008b, B:35:0x009b, B:22:0x0067, B:37:0x009e, B:39:0x00a3, B:40:0x00a4, B:21:0x0061, B:29:0x008c, B:31:0x0092), top: B:59:0x0021, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Path cross not found for [B:31:0x0092, B:34:0x009a], limit reached: 61 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0075 -> B:25:0x0078). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object r(defpackage.la3 r10) {
        /*
            boolean r0 = r10 instanceof defpackage.w26
            if (r0 == 0) goto L13
            r0 = r10
            w26 r0 = (defpackage.w26) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            w26 r0 = new w26
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.z
            jc3 r1 = defpackage.jc3.q
            int r2 = r0.A
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 != r5) goto L31
            ip1 r2 = r0.y
            rp1 r6 = r0.x
            bh r7 = r0.w
            java.util.concurrent.atomic.AtomicBoolean r8 = r0.v
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> Lae
            goto L78
        L31:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            return r4
        L37:
            defpackage.d26.N(r10)
            r10 = 6
            rp1 r6 = defpackage.rn3.d(r5, r10, r4)
            java.util.concurrent.atomic.AtomicBoolean r10 = new java.util.concurrent.atomic.AtomicBoolean
            r10.<init>(r3)
            zh1 r2 = new zh1
            r7 = 27
            r2.<init>(r10, r6, r7)
            java.lang.Object r7 = defpackage.xyf.d
            monitor-enter(r7)
            java.util.List r8 = defpackage.xyf.j     // Catch: java.lang.Throwable -> Lba
            java.util.ArrayList r8 = defpackage.ql2.g1(r8, r2)     // Catch: java.lang.Throwable -> Lba
            defpackage.xyf.j = r8     // Catch: java.lang.Throwable -> Lba
            monitor-exit(r7)
            defpackage.xyf.c()
            bh r7 = new bh
            r8 = 8
            r7.<init>(r2, r8)
            ip1 r2 = new ip1     // Catch: java.lang.Throwable -> Lae
            r2.<init>(r6)     // Catch: java.lang.Throwable -> Lae
            r8 = r10
        L67:
            r0.v = r8     // Catch: java.lang.Throwable -> Lae
            r0.w = r7     // Catch: java.lang.Throwable -> Lae
            r0.x = r6     // Catch: java.lang.Throwable -> Lae
            r0.y = r2     // Catch: java.lang.Throwable -> Lae
            r0.A = r5     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r10 = r2.a(r0)     // Catch: java.lang.Throwable -> Lae
            if (r10 != r1) goto L78
            return r1
        L78:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> Lae
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> Lae
            if (r10 == 0) goto La5
            java.lang.Object r10 = r2.c()     // Catch: java.lang.Throwable -> Lae
            woi r10 = (defpackage.woi) r10     // Catch: java.lang.Throwable -> Lae
            r8.set(r3)     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r10 = defpackage.xyf.d     // Catch: java.lang.Throwable -> Lae
            monitor-enter(r10)     // Catch: java.lang.Throwable -> Lae
            u26 r9 = defpackage.xyf.k     // Catch: java.lang.Throwable -> La2
            z3a r9 = r9.h     // Catch: java.lang.Throwable -> La2
            if (r9 == 0) goto L9a
            boolean r9 = r9.h()     // Catch: java.lang.Throwable -> La2
            if (r9 != r5) goto L9a
            r9 = r5
            goto L9b
        L9a:
            r9 = r3
        L9b:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lae
            if (r9 == 0) goto L67
            defpackage.xyf.c()     // Catch: java.lang.Throwable -> Lae
            goto L67
        La2:
            r0 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lae
            throw r0     // Catch: java.lang.Throwable -> Lae
        La5:
            r6.l(r4)     // Catch: java.lang.Throwable -> Lb5
            r7.d()
            woi r10 = defpackage.woi.a
            return r10
        Lae:
            r10 = move-exception
            throw r10     // Catch: java.lang.Throwable -> Lb0
        Lb0:
            r0 = move-exception
            defpackage.bv3.k(r6, r10)     // Catch: java.lang.Throwable -> Lb5
            throw r0     // Catch: java.lang.Throwable -> Lb5
        Lb5:
            r10 = move-exception
            r7.d()
            throw r10
        Lba:
            r10 = move-exception
            monitor-exit(r7)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq4.r(la3):java.lang.Object");
    }

    public static final void s(q0h q0hVar, int i2, int i3) {
        q0hVar.w = false;
        h5h h5hVar = q0hVar.z;
        int iMin = Math.min(i2, i3);
        int iMax = Math.max(i2, i3);
        q0hVar.c(iMin, iMax, "");
        if (h5hVar != null) {
            long jR = q6e.r(iMin, iMax, 0, h5hVar.a);
            if (h5h.d(jR)) {
                q0hVar.f(null);
            } else {
                q0hVar.e(h5h.g(jR), h5h.f(jR), null);
            }
        }
    }

    public static final void t(q0h q0hVar, int i2, int i3, CharSequence charSequence) {
        q0h q0hVar2;
        l42 l42Var = q0hVar.u;
        int iMin = Math.min(i2, i3);
        int iMax = Math.max(i2, i3);
        int i4 = 0;
        int i5 = iMin;
        while (i5 < iMax && i4 < charSequence.length() && charSequence.charAt(i4) == l42Var.charAt(i5)) {
            i4++;
            i5++;
        }
        int length = charSequence.length();
        int i6 = iMax;
        while (i6 > i5 && length > i4 && charSequence.charAt(length - 1) == l42Var.charAt(i6 - 1)) {
            length--;
            i6--;
        }
        if (i5 == i6 && i4 == length) {
            q0hVar.f(null);
            q0hVar.B = null;
            q0hVar2 = q0hVar;
        } else {
            CharSequence charSequenceSubSequence = (i4 == 0 && length == charSequence.length()) ? charSequence : charSequence.subSequence(i4, length);
            q0hVar2 = q0hVar;
            q0h.d(q0hVar2, i5, i6, charSequenceSubSequence, 0, false, 24);
        }
        int length2 = charSequence.length() + iMin;
        q0hVar2.g(ual.c(length2, length2));
    }

    public static final boolean u(int i2) {
        int i3 = Build.VERSION.PREVIEW_SDK_INT;
        if (i2 < 3700002) {
            return i2 == 3700001 && i3 == 3723;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v6, types: [uj8] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static vjk v() {
        dk8 dk8Var;
        oj8 oj8Var = new oj8((byte) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0));
        uj8 uj8Var = (uj8) oj8Var.t;
        if ((uj8Var == null) != true) {
            ds.r(i53.C("Key strength was already set to %s", uj8Var));
            return null;
        }
        uj8 uj8Var2 = vj8.t;
        oj8Var.t = uj8Var2;
        vjk vjkVar = new vjk();
        yx4 yx4Var = yx4.E;
        cs4 cs4Var = (cs4) oj8Var.u;
        if ((cs4Var == null ? 1 : 0) == 0) {
            ds.r(i53.C("key equivalence was already set to %s", cs4Var));
            throw null;
        }
        oj8Var.u = yx4Var;
        int i2 = dk8.B;
        ?? r1 = (uj8) oj8Var.t;
        tj8 tj8Var = vj8.q;
        if ((r1 != null ? r1 : tj8Var) == tj8Var) {
            dk8Var = new dk8(oj8Var, g.N);
        } else {
            if (r1 == null) {
                r1 = tj8Var;
            }
            if (r1 != uj8Var2) {
                throw new AssertionError();
            }
            dk8Var = new dk8(oj8Var, g.O);
        }
        vjkVar.q = dk8Var;
        return vjkVar;
    }

    public static d17 w(nz1 nz1Var) {
        nz1Var.getClass();
        int iOrdinal = nz1Var.ordinal();
        if (iOrdinal == 0) {
            return new d17(-64145379515432960L, -48038375982104576L, -19852781951123456L, wl2.c(0.45f, -64145379515432960L));
        }
        if (iOrdinal == 1) {
            return new d17(-2825783538089984L, -6274662218311139328L, -83562883710976L, wl2.c(0.36f, -2825783538089984L));
        }
        if (iOrdinal == 2) {
            return new d17(-2825783538089984L, -6274662218311139328L, -83562883710976L, wl2.c(0.4f, -2825783538089984L));
        }
        qp3.c();
        return null;
    }

    public static final ii3 x(lk5 lk5Var, int i2) {
        int iOrdinal = lk5Var.y1().ordinal();
        ii3 ii3Var = ii3.q;
        if (iOrdinal != 0) {
            ii3 ii3Var2 = ii3.t;
            if (iOrdinal == 1) {
                lk5 lk5VarP = gq4.P(lk5Var);
                if (lk5VarP == null) {
                    ds.i("ActiveParent with no focused child");
                    return null;
                }
                ii3 ii3VarX = x(lk5VarP, i2);
                ii3 ii3Var3 = ii3VarX != ii3Var ? ii3VarX : null;
                if (ii3Var3 != null) {
                    return ii3Var3;
                }
                if (lk5Var.I) {
                    return ii3Var;
                }
                lk5Var.I = true;
                try {
                    xj5 xj5VarV1 = lk5Var.v1();
                    by1 by1Var = new by1(i2);
                    uj5 uj5Var = (uj5) ((gt) rn3.T(lk5Var)).getFocusOwner();
                    lk5 lk5VarG = uj5Var.g();
                    xj5VarV1.k.j(by1Var);
                    lk5 lk5VarG2 = uj5Var.g();
                    if (by1Var.b) {
                        ck5 ck5Var = ck5.b;
                    } else {
                        if (lk5VarG == lk5VarG2 || lk5VarG2 == null) {
                            return ii3Var;
                        }
                        if (ck5.d != ck5.c) {
                            return ii3.u;
                        }
                    }
                    return ii3Var2;
                } finally {
                    lk5Var.I = false;
                }
            }
            if (iOrdinal == 2) {
                return ii3Var2;
            }
            if (iOrdinal != 3) {
                qp3.c();
                return null;
            }
        }
        return ii3Var;
    }

    public static final ii3 y(lk5 lk5Var, int i2) {
        if (!lk5Var.J) {
            lk5Var.J = true;
            try {
                xj5 xj5VarV1 = lk5Var.v1();
                by1 by1Var = new by1(i2);
                uj5 uj5Var = (uj5) ((gt) rn3.T(lk5Var)).getFocusOwner();
                lk5 lk5VarG = uj5Var.g();
                xj5VarV1.j.j(by1Var);
                lk5 lk5VarG2 = uj5Var.g();
                boolean z = by1Var.b;
                ii3 ii3Var = ii3.t;
                if (z) {
                    ck5 ck5Var = ck5.b;
                } else if (lk5VarG != lk5VarG2 && lk5VarG2 != null) {
                    if (ck5.d != ck5.c) {
                        return ii3.u;
                    }
                }
                return ii3Var;
            } finally {
                lk5Var.J = false;
            }
        }
        return ii3.q;
    }

    public static final ii3 z(lk5 lk5Var, int i2) {
        rr9 rr9VarK;
        aca acaVar;
        int iOrdinal = lk5Var.y1().ordinal();
        ii3 ii3Var = ii3.q;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                lk5 lk5VarP = gq4.P(lk5Var);
                if (lk5VarP != null) {
                    return x(lk5VarP, i2);
                }
                ds.i("ActiveParent with no focused child");
                return null;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    qp3.c();
                    return null;
                }
                if (!lk5Var.q.F) {
                    j17.c("visitAncestors called on an unattached node");
                }
                rr9 rr9Var = lk5Var.q.w;
                ci7 ci7VarS = rn3.S(lk5Var);
                loop0: while (true) {
                    if (ci7VarS == null) {
                        rr9VarK = null;
                        break;
                    }
                    if ((((rr9) ci7VarS.Y.g).v & 1024) != 0) {
                        while (rr9Var != null) {
                            if ((rr9Var.u & 1024) != 0) {
                                rr9VarK = rr9Var;
                                h4a h4aVar = null;
                                while (rr9VarK != null) {
                                    if (rr9VarK instanceof lk5) {
                                        break loop0;
                                    }
                                    if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                                        int i3 = 0;
                                        for (rr9 rr9Var2 = ((sz3) rr9VarK).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                                            if ((rr9Var2.u & 1024) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    rr9VarK = rr9Var2;
                                                } else {
                                                    if (h4aVar == null) {
                                                        h4aVar = new h4a(0, new rr9[16]);
                                                    }
                                                    if (rr9VarK != null) {
                                                        h4aVar.b(rr9VarK);
                                                        rr9VarK = null;
                                                    }
                                                    h4aVar.b(rr9Var2);
                                                }
                                            }
                                        }
                                        if (i3 != 1) {
                                        }
                                    }
                                    rr9VarK = rn3.K(h4aVar);
                                }
                            }
                            rr9Var = rr9Var.w;
                        }
                    }
                    ci7VarS = ci7VarS.v();
                    rr9Var = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
                }
                lk5 lk5Var2 = (lk5) rr9VarK;
                if (lk5Var2 == null) {
                    return ii3Var;
                }
                int iOrdinal2 = lk5Var2.y1().ordinal();
                if (iOrdinal2 == 0) {
                    return y(lk5Var2, i2);
                }
                if (iOrdinal2 == 1) {
                    return z(lk5Var2, i2);
                }
                if (iOrdinal2 == 2) {
                    return ii3.t;
                }
                if (iOrdinal2 != 3) {
                    qp3.c();
                    return null;
                }
                ii3 ii3VarZ = z(lk5Var2, i2);
                ii3 ii3Var2 = ii3VarZ != ii3Var ? ii3VarZ : null;
                return ii3Var2 == null ? y(lk5Var2, i2) : ii3Var2;
            }
        }
        return ii3Var;
    }
}
