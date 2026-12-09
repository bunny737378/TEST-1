package defpackage;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class rcl {
    public static final rcl c = new rcl(lcl.b, icl.A());
    public final lcl a;
    public final icl b;

    public rcl(lcl lclVar, icl iclVar) {
        lclVar.getClass();
        this.a = lclVar;
        this.b = iclVar;
    }

    public static rcl a() {
        return c;
    }

    public static rcl b(gj2 gj2Var) throws vok {
        lcl lclVarB;
        int iA0 = gj2Var.a0();
        if (iA0 > 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(iA0).length() + 44);
            sb.append("Unsupported version: ");
            sb.append(iA0);
            sb.append(". Current version is: 1");
            throw new vok(sb.toString());
        }
        gj2Var.a0();
        int iG0 = gj2Var.g0(gj2Var.Y());
        aok aokVar = aok.a;
        int i = knk.a;
        icl iclVarZ = icl.z(gj2Var, aok.b);
        gj2Var.z(iG0);
        vh3 vh3Var = new vh3();
        Inflater inflater = (Inflater) vh3Var.t;
        try {
            int iY = gj2Var.Y();
            if (iY > 12288) {
                int iG1 = gj2Var.g0(iY);
                try {
                    lclVarB = lcl.b(gj2.G(new InflaterInputStream(new jcl(vh3Var, gj2Var), inflater, 4096)));
                    inflater.reset();
                    int iA = gj2Var.A();
                    if (iA > 0) {
                        gj2Var.F(iA);
                    }
                    gj2Var.z(iG1);
                } catch (Throwable th) {
                    inflater.reset();
                    throw th;
                }
            } else {
                inflater.setInput(gj2Var.D(iY));
                try {
                    lclVarB = lcl.b(gj2.G(new jcl(vh3Var)));
                    inflater.reset();
                } catch (Throwable th2) {
                    inflater.reset();
                    throw th2;
                }
            }
            vh3Var.close();
            return new rcl(lclVarB, iclVarZ);
        } catch (Throwable th3) {
            try {
                vh3Var.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:92:0x020d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final lcl c() {
        i2d i2dVarB;
        lcl lclVar;
        long j;
        HashMap map;
        lcl lclVar2 = null;
        lcl lclVar3 = this.a;
        if (lclVar3 == null) {
            try {
                Inflater inflater = new Inflater(true);
                try {
                    throw null;
                } catch (Throwable th) {
                    try {
                        inflater.end();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (IOException e) {
                throw new IllegalStateException("Failed to inflate raw flags", e);
            }
        }
        icl iclVar = this.b;
        if (iclVar.x() > 0) {
            Collection<bcl> collectionValues = iclVar.y().values();
            int i = 0;
            if (collectionValues == null) {
                i2dVarB = i2d.z;
            } else {
                px6 px6Var = new px6(4);
                for (bcl bclVar : collectionValues) {
                    int iH = bclVar.H();
                    int i2 = iH - 1;
                    if (iH == 0) {
                        throw null;
                    }
                    if (i2 == 0) {
                        px6Var.g(bclVar.t(), Long.valueOf(bclVar.u()));
                    } else if (i2 == 1) {
                        px6Var.g(bclVar.t(), Boolean.valueOf(bclVar.v()));
                    } else if (i2 == 2) {
                        px6Var.g(bclVar.t(), Double.valueOf(bclVar.w()));
                    } else if (i2 == 3) {
                        px6Var.g(bclVar.t(), bclVar.x());
                    } else {
                        if (i2 != 4) {
                            ds.r("Could not serialize Flag for override: ".concat(String.valueOf(bclVar.t())));
                            return null;
                        }
                        px6Var.g(bclVar.t(), bclVar.y().p());
                    }
                }
                i2dVarB = px6Var.b(false);
            }
            if (!i2dVarB.isEmpty()) {
                HashMap map2 = new HashMap(i2dVarB);
                k2d k2dVar = lclVar3.a;
                ux6 ux6Var = new ux6(4);
                npi it = k2dVar.iterator();
                while (true) {
                    fx6 fx6Var = (fx6) it;
                    if (!fx6Var.hasNext()) {
                        for (String str : map2.keySet()) {
                            Object obj = map2.get(str);
                            int length = str.length();
                            if (length > 19 || length == 0) {
                                lclVar = lclVar2;
                                map = map2;
                            } else {
                                long jCharAt = str.charAt(i) - '0';
                                if (jCharAt < 1 || jCharAt > 9) {
                                    lclVar = lclVar2;
                                } else {
                                    int i3 = 1;
                                    while (true) {
                                        if (i3 >= length) {
                                            lclVar = lclVar2;
                                            map = map2;
                                            j = (jCharAt < 0 || jCharAt > 2305843009213693951L) ? 0L : jCharAt;
                                        } else {
                                            int iCharAt = str.charAt(i3) - '0';
                                            lclVar = lclVar2;
                                            if (((iCharAt < 0 ? 1 : i) | (iCharAt > 9 ? 1 : i)) == 0) {
                                                jCharAt = (jCharAt * 10) + ((long) iCharAt);
                                                i3++;
                                                map2 = map2;
                                                lclVar2 = lclVar;
                                                i = 0;
                                            }
                                        }
                                    }
                                }
                                map = map2;
                            }
                            String str2 = j == 0 ? str : lclVar;
                            if (obj instanceof String) {
                                ux6Var.a(new kcl(j, str2, 4, 0L, obj));
                            } else if (obj instanceof byte[]) {
                                ux6Var.a(new kcl(j, str2, 5, 0L, obj));
                            } else if (obj instanceof Boolean) {
                                ux6Var.a(new kcl(j, str2, ((Boolean) obj).booleanValue() ? 1 : 0, 0L, null));
                            } else if (obj instanceof Long) {
                                ux6Var.a(new kcl(j, str2, 2, ((Long) obj).longValue(), null));
                            } else {
                                if (!(obj instanceof Double)) {
                                    String strValueOf = String.valueOf(obj);
                                    ds.r(cg5.r(new StringBuilder(str.length() + 28 + strValueOf.length()), "Cannot serialize override ", str, ": ", strValueOf));
                                    return lclVar;
                                }
                                ux6Var.a(new kcl(j, str2, 3, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null));
                            }
                            map2 = map;
                            lclVar2 = lclVar;
                            i = 0;
                        }
                        return new lcl(ux6Var.c());
                    }
                    kcl kclVar = (kcl) fx6Var.next();
                    String string = kclVar.t;
                    long j2 = kclVar.q;
                    if (string == null) {
                        string = Long.toString(j2);
                    }
                    Object objRemove = map2.remove(string);
                    if (objRemove == null) {
                        ux6Var.a(kclVar);
                    } else if (objRemove instanceof String) {
                        ux6Var.a(new kcl(kclVar.q, kclVar.t, 4, 0L, objRemove));
                    } else if (objRemove instanceof byte[]) {
                        ux6Var.a(new kcl(kclVar.q, kclVar.t, 5, 0L, objRemove));
                    } else if (objRemove instanceof Boolean) {
                        ux6Var.a(new kcl(kclVar.q, kclVar.t, ((Boolean) objRemove).booleanValue() ? 1 : 0, 0L, null));
                    } else if (objRemove instanceof Long) {
                        ux6Var.a(new kcl(kclVar.q, kclVar.t, 2, ((Long) objRemove).longValue(), null));
                    } else {
                        if (!(objRemove instanceof Double)) {
                            String string2 = kclVar.t;
                            if (string2 == null) {
                                string2 = Long.toString(j2);
                            }
                            String string3 = objRemove.toString();
                            throw new IllegalStateException(cg5.r(new StringBuilder(String.valueOf(string2).length() + 46 + string3.length()), "Cannot serialize override for existing flag ", string2, ": ", string3));
                        }
                        ux6Var.a(new kcl(kclVar.q, kclVar.t, 3, Double.doubleToRawLongBits(((Double) objRemove).doubleValue()), null));
                    }
                }
            }
        }
        return lclVar3;
    }

    public final String d() {
        return this.b.t();
    }

    public final String e() {
        return this.b.v();
    }

    public final long f() {
        return this.b.w();
    }

    public final onk g() {
        return this.b.u();
    }

    public final Map h() {
        icl iclVar = this.b;
        if (iclVar.x() == 0) {
            return null;
        }
        return iclVar.y();
    }

    public final void i() {
        lcl lclVar = this.a;
        lclVar.getClass();
        if (lclVar.a.isEmpty()) {
            icl.A().equals(this.b);
        }
    }
}
