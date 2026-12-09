package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tz8 {
    public final ha7 a;

    public tz8(ha7 ha7Var) {
        ha7Var.getClass();
        this.a = ha7Var;
    }

    public static String a(zs8 zs8Var) {
        Integer numC;
        if (zs8Var != null && (numC = zs8Var.c()) != null) {
            if (numC.intValue() <= 0) {
                numC = null;
            }
            if (numC != null) {
                return String.valueOf(numC.intValue());
            }
        }
        return null;
    }

    public static lv4 b(String str, wr8 wr8Var) {
        Integer numE;
        str.getClass();
        wr8Var.getClass();
        Integer numE2 = wr8Var.e();
        String strValueOf = null;
        if (numE2 != null) {
            int iIntValue = numE2.intValue();
            Integer numC = wr8Var.c();
            if (numC != null) {
                int iIntValue2 = numC.intValue();
                zs8 zs8VarB = wr8Var.b();
                Integer numC2 = zs8VarB != null ? zs8VarB.c() : null;
                zs8 zs8VarB2 = wr8Var.b();
                if (zs8VarB2 != null && (numE = zs8VarB2.e()) != null) {
                    strValueOf = String.valueOf(numE.intValue());
                }
                return new lv4(str, iIntValue, iIntValue2, null, numC2, null, null, wr8Var.a(), false, null, null, null, null, wr8Var.d(), null, 0, null, strValueOf, wr8Var.g(), 3391185);
            }
        }
        return null;
    }

    public static x1j d(sz8 sz8Var) {
        String str;
        sz8Var.getClass();
        k3b k3bVarW = leg.W(sz8Var.m());
        Integer num = (Integer) k3bVarW.q;
        Integer num2 = (Integer) k3bVarW.t;
        String strValueOf = String.valueOf(sz8Var.c());
        String strM = sz8Var.m();
        String str2 = sz8Var.o() ? "episode" : "movie";
        String strU0 = "";
        if (!sz8Var.o()) {
            String strB = sz8Var.b();
            if (strB != null) {
                str = strB;
            }
            Integer numL = sz8Var.l();
            String strK = sz8Var.k();
            Integer numN = sz8Var.n();
            String strF = sz8Var.f();
            String strG = sz8Var.g();
            Integer numE = sz8Var.e();
            Integer numA = sz8Var.a();
            Integer numD = sz8Var.d();
            String strI = sz8Var.i();
            Integer numH = sz8Var.h();
            gu3 gu3Var = gu3.a;
            return new x1j(strValueOf, strM, "watch", str2, str, numL, strK, numN, strF, strG, numE, numA, numD, strI, numH, num, num2, gu3.A(), se6.q, null, 15728641);
        }
        String strF2 = sz8Var.f();
        strU0 = strF2 != null ? strF2 : "";
        Integer numE2 = sz8Var.e();
        int iIntValue = numE2 != null ? numE2.intValue() : 0;
        Integer numA2 = sz8Var.a();
        strU0 = leg.U0(iIntValue, numA2 != null ? numA2.intValue() : 0, strU0);
        str = strU0;
        Integer numL2 = sz8Var.l();
        String strK2 = sz8Var.k();
        Integer numN2 = sz8Var.n();
        String strF3 = sz8Var.f();
        String strG2 = sz8Var.g();
        Integer numE3 = sz8Var.e();
        Integer numA3 = sz8Var.a();
        Integer numD2 = sz8Var.d();
        String strI2 = sz8Var.i();
        Integer numH2 = sz8Var.h();
        gu3 gu3Var2 = gu3.a;
        return new x1j(strValueOf, strM, "watch", str2, str, numL2, strK2, numN2, strF3, strG2, numE3, numA3, numD2, strI2, numH2, num, num2, gu3.A(), se6.q, null, 15728641);
    }

    public static n0a e(tz8 tz8Var, ay8 ay8Var, d3j d3jVar, String str, String str2, Integer num, String str3, Double d, int i) {
        Integer num2;
        Integer numB;
        zs8 zs8VarA;
        zs8 zs8VarA2;
        d3j d3jVar2 = (i & 2) != 0 ? d3j.q : d3jVar;
        String strZ = null;
        String str4 = (i & 4) != 0 ? null : str;
        String str5 = (i & 8) != 0 ? null : str2;
        Integer num3 = (i & 16) != 0 ? null : num;
        String str6 = (i & 32) != 0 ? null : str3;
        Double d2 = (i & 64) != 0 ? null : d;
        tz8Var.getClass();
        String strA = a(ay8Var != null ? ay8Var.a() : null);
        if (strA == null) {
            return null;
        }
        Integer numC = (ay8Var == null || (zs8VarA2 = ay8Var.a()) == null) ? null : zs8VarA2.c();
        String strA2 = (ay8Var == null || (zs8VarA = ay8Var.a()) == null) ? null : zs8VarA.a();
        String strC = ay8Var != null ? ay8Var.c() : null;
        if (strC == null) {
            strC = "";
        }
        String str7 = strC;
        if (ay8Var != null) {
            Integer numD = ay8Var.d();
            numB = ay8Var.b();
            num2 = numD;
        } else {
            num2 = null;
            numB = null;
        }
        if (str4 != null) {
            gu3 gu3Var = gu3.a;
            strZ = gu3.z(str4);
        }
        return new n0a(strA, numC, strA2, (String) null, str7, num2, d3jVar2, num3, d2, strZ, str5, str6, 0L, numB, (Double) null, (String) null, (Long) null, 0, false, false, 2072593);
    }

    public static sz8 f(i89 i89Var) {
        Integer numE;
        Integer numC;
        zs8 zs8VarA;
        i89Var.getClass();
        Long lC = i89Var.c();
        Integer numC2 = null;
        if (lC != null) {
            long jLongValue = lC.longValue();
            gu3 gu3Var = gu3.a;
            String strD = i89Var.d();
            if (strD != null || (strD = i89Var.b()) != null) {
                String strZ = gu3.z(strD);
                wr8 wr8VarA = i89Var.a();
                if (wr8VarA != null) {
                    v49 v49VarF = wr8VarA.f();
                    String strA = a(v49VarF != null ? v49VarF.a() : null);
                    if (strA != null && (numE = wr8VarA.e()) != null && (numC = wr8VarA.c()) != null) {
                        String strA2 = wr8VarA.a();
                        v49 v49VarF2 = wr8VarA.f();
                        String strC = v49VarF2 != null ? v49VarF2.c() : null;
                        zs8 zs8VarB = wr8VarA.b();
                        Integer numC3 = zs8VarB != null ? zs8VarB.c() : null;
                        v49 v49VarF3 = wr8VarA.f();
                        if (v49VarF3 != null && (zs8VarA = v49VarF3.a()) != null) {
                            numC2 = zs8VarA.c();
                        }
                        return new sz8(jLongValue, strZ, null, strA, numE, numC, strA2, strC, null, numC3, numC2, wr8VarA.d(), wr8VarA.g(), 260);
                    }
                }
            }
        }
        return null;
    }

    public static sz8 g(l89 l89Var) {
        String strA;
        l89Var.getClass();
        Long lC = l89Var.c();
        if (lC != null) {
            long jLongValue = lC.longValue();
            gu3 gu3Var = gu3.a;
            String strD = l89Var.d();
            if (strD != null || (strD = l89Var.a()) != null) {
                String strZ = gu3.z(strD);
                ay8 ay8VarB = l89Var.b();
                if (ay8VarB != null && (strA = a(ay8VarB.a())) != null) {
                    String strC = ay8VarB.c();
                    Integer numD = ay8VarB.d();
                    zs8 zs8VarA = ay8VarB.a();
                    return new sz8(jLongValue, strZ, strA, null, null, null, strC, null, numD, zs8VarA != null ? zs8VarA.c() : null, null, ay8VarB.b(), null, 5304);
                }
            }
        }
        return null;
    }

    public static cze h(tz8 tz8Var, v49 v49Var, String str, Integer num, String str2, Double d, int i) {
        zs8 zs8VarA;
        Integer num2;
        String str3;
        zs8 zs8VarA2;
        zs8 zs8VarA3;
        String str4 = (i & 4) != 0 ? null : str;
        boolean z = (i & 8) == 0;
        Integer num3 = (i & 16) != 0 ? null : num;
        String str5 = (i & 32) != 0 ? null : str2;
        Double d2 = (i & 64) != 0 ? null : d;
        tz8Var.getClass();
        String strA = a(v49Var != null ? v49Var.a() : null);
        if (strA == null) {
            return null;
        }
        Integer numC = (v49Var == null || (zs8VarA3 = v49Var.a()) == null) ? null : zs8VarA3.c();
        String strA2 = (v49Var == null || (zs8VarA2 = v49Var.a()) == null) ? null : zs8VarA2.a();
        String strC = v49Var != null ? v49Var.c() : null;
        if (strC == null) {
            strC = "";
        }
        String str6 = strC;
        if (v49Var != null) {
            Integer numD = v49Var.d();
            String strB = v49Var.b();
            zs8VarA = v49Var.a();
            num2 = numD;
            str3 = strB;
        } else {
            zs8VarA = null;
            num2 = null;
            str3 = null;
        }
        return new cze(strA, numC, strA2, null, null, str6, num2, null, z, false, num3, d2, null, null, 0, null, str4, str5, null, 0L, null, null, null, 0, str3, null, tz8Var.c(zs8VarA), false, 1536057009, 3);
    }

    public final String c(zs8 zs8Var) {
        Integer numD;
        String strB;
        Integer numE;
        if (zs8Var == null || (numD = zs8Var.d()) == null || numD.intValue() <= 0) {
            numD = null;
        }
        if (zs8Var == null || (strB = zs8Var.b()) == null || xcg.X0(strB)) {
            strB = null;
        }
        if (zs8Var == null || (numE = zs8Var.e()) == null || numE.intValue() <= 0) {
            numE = null;
        }
        if (numD == null && strB == null && numE == null) {
            return null;
        }
        qb7 qb7Var = new qb7((byte) 0);
        if (numD != null) {
            qb7Var.c("trakt", xa7.a(Integer.valueOf(numD.intValue())));
        }
        if (strB != null) {
            qb7Var.c("mdblist", xa7.b(strB));
        }
        if (numE != null) {
            qb7Var.c("tvdb", xa7.a(Integer.valueOf(numE.intValue())));
        }
        pb7 pb7VarA = qb7Var.a();
        ha7 ha7Var = this.a;
        ha7Var.getClass();
        return ha7Var.c(pb7.Companion.serializer(), pb7VarA);
    }
}
