package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class lhf implements xyb {
    public final t4f a;
    public final rg5 b;
    public final rg5 c;

    public lhf(t4f t4fVar) {
        t4fVar.getClass();
        this.a = t4fVar;
        ov0 ov0Var = wv0.Companion;
        this.b = t4fVar.j;
        this.c = t4fVar.l;
    }

    @Override // defpackage.xyb
    public final Object a(String str, xta xtaVar) {
        return null;
    }

    @Override // defpackage.xyb
    public final Object b(int i, int i2, la3 la3Var, String str) {
        return new z2b(mp4.q, new b3b(i, i2, 1, 0));
    }

    @Override // defpackage.xyb
    public final Object c(String str, ja3 ja3Var) {
        return mp4.q;
    }

    @Override // defpackage.xyb
    public final Object d(String str, tyb tybVar, boolean z, int i, int i2, ja3 ja3Var) {
        return new are();
    }

    @Override // defpackage.xyb
    public final rg5 e() {
        return this.c;
    }

    @Override // defpackage.xyb
    public final Object f(int i, String str, String str2, int i2, ja3 ja3Var) {
        return new xe6();
    }

    @Override // defpackage.xyb
    public final Object g(int i, String str, String str2, int i2, ja3 ja3Var) {
        return new xe6();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xyb
    public final Object i(la3 la3Var) {
        khf khfVar;
        if (la3Var instanceof khf) {
            khfVar = (khf) la3Var;
            int i = khfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                khfVar.x = i - Integer.MIN_VALUE;
            } else {
                khfVar = new khf(this, la3Var);
            }
        } else {
            khfVar = new khf(this, la3Var);
        }
        Object objU = khfVar.v;
        int i2 = khfVar.x;
        if (i2 == 0) {
            d26.N(objU);
            khfVar.x = 1;
            objU = u(khfVar);
            Object obj = jc3.q;
            if (objU == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objU);
        }
        nui nuiVar = (nui) objU;
        return nuiVar != null ? nuiVar : new acd(new Exception("Simkl identity not available"));
    }

    @Override // defpackage.xyb
    public final Object j(String str, ja3 ja3Var) {
        ArrayList arrayList = null;
        return new i3j(arrayList, arrayList, 7);
    }

    @Override // defpackage.xyb
    public final Object k(int i, int i2, la3 la3Var, String str, String str2) {
        return new xe6();
    }

    @Override // defpackage.xyb
    public final Object m(int i, String str, String str2, int i2, ja3 ja3Var) {
        return new xe6();
    }

    @Override // defpackage.xyb
    public final Object n(String str, ja3 ja3Var) {
        return null;
    }

    @Override // defpackage.xyb
    public final Object o(String str, ja3 ja3Var) {
        return new y7j(3, (ArrayList) null);
    }

    @Override // defpackage.xyb
    public final Object r(String str, ja3 ja3Var) {
        return new acd(new UnsupportedOperationException("Simkl does not expose other-user profiles"));
    }

    @Override // defpackage.xyb
    public final rg5 s() {
        return this.b;
    }

    @Override // defpackage.xyb
    public final Object t(int i, String str, String str2, int i2, ja3 ja3Var) {
        return new xe6();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0094  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a1 A[PHI: r1 r3
      0x00a1: PHI (r1v7 java.lang.Object) = (r1v6 java.lang.Object), (r1v1 java.lang.Object) binds: [B:25:0x009f, B:17:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x00a1: PHI (r3v4 java.lang.String) = (r3v3 java.lang.String), (r3v5 java.lang.String) binds: [B:25:0x009f, B:17:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cf A[PHI: r1 r3 r6 r7 r8
      0x00cf: PHI (r1v13 java.lang.Object) = (r1v12 java.lang.Object), (r1v1 java.lang.Object) binds: [B:30:0x00cd, B:15:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r3v9 java.lang.String) = (r3v6 java.lang.String), (r3v11 java.lang.String) binds: [B:30:0x00cd, B:15:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r6v6 java.lang.String) = (r6v4 java.lang.String), (r6v8 java.lang.String) binds: [B:30:0x00cd, B:15:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r7v5 java.lang.String) = (r7v2 java.lang.String), (r7v7 java.lang.String) binds: [B:30:0x00cd, B:15:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x00cf: PHI (r8v4 java.lang.String) = (r8v1 java.lang.String), (r8v5 java.lang.String) binds: [B:30:0x00cd, B:15:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:37:0x010c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.xyb
    public final Object u(ja3 ja3Var) {
        jhf jhfVar;
        String str;
        String str2;
        Object objV;
        String str3;
        String str4;
        String str5;
        String str6;
        Object objV2;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Object objV3;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        if (ja3Var instanceof jhf) {
            jhfVar = (jhf) ja3Var;
            int i = jhfVar.E;
            if ((i & Integer.MIN_VALUE) != 0) {
                jhfVar.E = i - Integer.MIN_VALUE;
            } else {
                jhfVar = new jhf(this, ja3Var);
            }
        } else {
            jhfVar = new jhf(this, ja3Var);
        }
        Object objV4 = jhfVar.C;
        int i2 = jhfVar.E;
        t4f t4fVar = this.a;
        jc3 jc3Var = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objV4);
                rg5 rg5Var = t4fVar.k;
                jhfVar.E = 1;
                objV4 = bf3.v(rg5Var, jhfVar);
                if (objV4 != jc3Var) {
                    str = (String) objV4;
                    if (str == null) {
                        return null;
                    }
                    rg5 rg5Var2 = t4fVar.l;
                    jhfVar.v = str;
                    jhfVar.E = 2;
                    objV4 = bf3.v(rg5Var2, jhfVar);
                    if (objV4 != jc3Var) {
                        str2 = (String) objV4;
                        rg5 rg5Var3 = t4fVar.j;
                        jhfVar.v = str;
                        jhfVar.w = str2;
                        jhfVar.x = str;
                        jhfVar.E = 3;
                        objV = bf3.v(rg5Var3, jhfVar);
                        if (objV != jc3Var) {
                            str3 = str2;
                            str4 = str;
                            objV4 = objV;
                            str5 = (String) objV4;
                            rg5 rg5Var4 = t4fVar.m;
                            jhfVar.v = null;
                            jhfVar.w = str3;
                            jhfVar.x = str4;
                            jhfVar.y = str5;
                            jhfVar.z = str;
                            jhfVar.E = 4;
                            objV4 = bf3.v(rg5Var4, jhfVar);
                            if (objV4 != jc3Var) {
                                str6 = (String) objV4;
                                rg5 rg5Var5 = t4fVar.n;
                                jhfVar.v = null;
                                jhfVar.w = str3;
                                jhfVar.x = str4;
                                jhfVar.y = str5;
                                jhfVar.z = str;
                                jhfVar.A = str6;
                                jhfVar.E = 5;
                                objV2 = bf3.v(rg5Var5, jhfVar);
                                if (objV2 != jc3Var) {
                                    String str17 = str;
                                    str7 = str6;
                                    objV4 = objV2;
                                    str8 = str4;
                                    str9 = str5;
                                    str10 = str17;
                                    str11 = (String) objV4;
                                    o4f o4fVar = t4fVar.u;
                                    jhfVar.v = null;
                                    jhfVar.w = str3;
                                    jhfVar.x = str8;
                                    jhfVar.y = str9;
                                    jhfVar.z = str10;
                                    jhfVar.A = str7;
                                    jhfVar.B = str11;
                                    jhfVar.E = 6;
                                    objV3 = bf3.v(o4fVar, jhfVar);
                                    if (objV3 != jc3Var) {
                                        str12 = str11;
                                        str13 = str10;
                                        str14 = str9;
                                        str15 = str3;
                                        str16 = str8;
                                        objV4 = objV3;
                                        return new nui(str15, str16, str14, str13, (String) null, str7, str12, yg7.I((String) objV4), 144);
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 1:
                d26.N(objV4);
                str = (String) objV4;
                if (str == null) {
                    return null;
                }
                rg5 rg5Var6 = t4fVar.l;
                jhfVar.v = str;
                jhfVar.E = 2;
                objV4 = bf3.v(rg5Var6, jhfVar);
                if (objV4 != jc3Var) {
                    str2 = (String) objV4;
                    rg5 rg5Var7 = t4fVar.j;
                    jhfVar.v = str;
                    jhfVar.w = str2;
                    jhfVar.x = str;
                    jhfVar.E = 3;
                    objV = bf3.v(rg5Var7, jhfVar);
                    if (objV != jc3Var) {
                        str3 = str2;
                        str4 = str;
                        objV4 = objV;
                        str5 = (String) objV4;
                        rg5 rg5Var8 = t4fVar.m;
                        jhfVar.v = null;
                        jhfVar.w = str3;
                        jhfVar.x = str4;
                        jhfVar.y = str5;
                        jhfVar.z = str;
                        jhfVar.E = 4;
                        objV4 = bf3.v(rg5Var8, jhfVar);
                        if (objV4 != jc3Var) {
                            str6 = (String) objV4;
                            rg5 rg5Var9 = t4fVar.n;
                            jhfVar.v = null;
                            jhfVar.w = str3;
                            jhfVar.x = str4;
                            jhfVar.y = str5;
                            jhfVar.z = str;
                            jhfVar.A = str6;
                            jhfVar.E = 5;
                            objV2 = bf3.v(rg5Var9, jhfVar);
                            if (objV2 != jc3Var) {
                                String str18 = str;
                                str7 = str6;
                                objV4 = objV2;
                                str8 = str4;
                                str9 = str5;
                                str10 = str18;
                                str11 = (String) objV4;
                                o4f o4fVar2 = t4fVar.u;
                                jhfVar.v = null;
                                jhfVar.w = str3;
                                jhfVar.x = str8;
                                jhfVar.y = str9;
                                jhfVar.z = str10;
                                jhfVar.A = str7;
                                jhfVar.B = str11;
                                jhfVar.E = 6;
                                objV3 = bf3.v(o4fVar2, jhfVar);
                                if (objV3 != jc3Var) {
                                    str12 = str11;
                                    str13 = str10;
                                    str14 = str9;
                                    str15 = str3;
                                    str16 = str8;
                                    objV4 = objV3;
                                    return new nui(str15, str16, str14, str13, (String) null, str7, str12, yg7.I((String) objV4), 144);
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 2:
                str = jhfVar.v;
                d26.N(objV4);
                str2 = (String) objV4;
                rg5 rg5Var10 = t4fVar.j;
                jhfVar.v = str;
                jhfVar.w = str2;
                jhfVar.x = str;
                jhfVar.E = 3;
                objV = bf3.v(rg5Var10, jhfVar);
                if (objV != jc3Var) {
                    str3 = str2;
                    str4 = str;
                    objV4 = objV;
                    str5 = (String) objV4;
                    rg5 rg5Var11 = t4fVar.m;
                    jhfVar.v = null;
                    jhfVar.w = str3;
                    jhfVar.x = str4;
                    jhfVar.y = str5;
                    jhfVar.z = str;
                    jhfVar.E = 4;
                    objV4 = bf3.v(rg5Var11, jhfVar);
                    if (objV4 != jc3Var) {
                        str6 = (String) objV4;
                        rg5 rg5Var12 = t4fVar.n;
                        jhfVar.v = null;
                        jhfVar.w = str3;
                        jhfVar.x = str4;
                        jhfVar.y = str5;
                        jhfVar.z = str;
                        jhfVar.A = str6;
                        jhfVar.E = 5;
                        objV2 = bf3.v(rg5Var12, jhfVar);
                        if (objV2 != jc3Var) {
                            String str19 = str;
                            str7 = str6;
                            objV4 = objV2;
                            str8 = str4;
                            str9 = str5;
                            str10 = str19;
                            str11 = (String) objV4;
                            o4f o4fVar3 = t4fVar.u;
                            jhfVar.v = null;
                            jhfVar.w = str3;
                            jhfVar.x = str8;
                            jhfVar.y = str9;
                            jhfVar.z = str10;
                            jhfVar.A = str7;
                            jhfVar.B = str11;
                            jhfVar.E = 6;
                            objV3 = bf3.v(o4fVar3, jhfVar);
                            if (objV3 != jc3Var) {
                                str12 = str11;
                                str13 = str10;
                                str14 = str9;
                                str15 = str3;
                                str16 = str8;
                                objV4 = objV3;
                                return new nui(str15, str16, str14, str13, (String) null, str7, str12, yg7.I((String) objV4), 144);
                            }
                        }
                    }
                }
                return jc3Var;
            case 3:
                String str20 = jhfVar.x;
                String str21 = jhfVar.w;
                String str22 = jhfVar.v;
                d26.N(objV4);
                str4 = str20;
                str = str22;
                str3 = str21;
                str5 = (String) objV4;
                rg5 rg5Var13 = t4fVar.m;
                jhfVar.v = null;
                jhfVar.w = str3;
                jhfVar.x = str4;
                jhfVar.y = str5;
                jhfVar.z = str;
                jhfVar.E = 4;
                objV4 = bf3.v(rg5Var13, jhfVar);
                if (objV4 != jc3Var) {
                    str6 = (String) objV4;
                    rg5 rg5Var14 = t4fVar.n;
                    jhfVar.v = null;
                    jhfVar.w = str3;
                    jhfVar.x = str4;
                    jhfVar.y = str5;
                    jhfVar.z = str;
                    jhfVar.A = str6;
                    jhfVar.E = 5;
                    objV2 = bf3.v(rg5Var14, jhfVar);
                    if (objV2 != jc3Var) {
                        String str110 = str;
                        str7 = str6;
                        objV4 = objV2;
                        str8 = str4;
                        str9 = str5;
                        str10 = str110;
                        str11 = (String) objV4;
                        o4f o4fVar4 = t4fVar.u;
                        jhfVar.v = null;
                        jhfVar.w = str3;
                        jhfVar.x = str8;
                        jhfVar.y = str9;
                        jhfVar.z = str10;
                        jhfVar.A = str7;
                        jhfVar.B = str11;
                        jhfVar.E = 6;
                        objV3 = bf3.v(o4fVar4, jhfVar);
                        if (objV3 != jc3Var) {
                            str12 = str11;
                            str13 = str10;
                            str14 = str9;
                            str15 = str3;
                            str16 = str8;
                            objV4 = objV3;
                            return new nui(str15, str16, str14, str13, (String) null, str7, str12, yg7.I((String) objV4), 144);
                        }
                    }
                }
                return jc3Var;
            case 4:
                str = jhfVar.z;
                str5 = jhfVar.y;
                str4 = jhfVar.x;
                str3 = jhfVar.w;
                d26.N(objV4);
                str6 = (String) objV4;
                rg5 rg5Var15 = t4fVar.n;
                jhfVar.v = null;
                jhfVar.w = str3;
                jhfVar.x = str4;
                jhfVar.y = str5;
                jhfVar.z = str;
                jhfVar.A = str6;
                jhfVar.E = 5;
                objV2 = bf3.v(rg5Var15, jhfVar);
                if (objV2 != jc3Var) {
                    String str111 = str;
                    str7 = str6;
                    objV4 = objV2;
                    str8 = str4;
                    str9 = str5;
                    str10 = str111;
                    str11 = (String) objV4;
                    o4f o4fVar5 = t4fVar.u;
                    jhfVar.v = null;
                    jhfVar.w = str3;
                    jhfVar.x = str8;
                    jhfVar.y = str9;
                    jhfVar.z = str10;
                    jhfVar.A = str7;
                    jhfVar.B = str11;
                    jhfVar.E = 6;
                    objV3 = bf3.v(o4fVar5, jhfVar);
                    if (objV3 != jc3Var) {
                        str12 = str11;
                        str13 = str10;
                        str14 = str9;
                        str15 = str3;
                        str16 = str8;
                        objV4 = objV3;
                        return new nui(str15, str16, str14, str13, (String) null, str7, str12, yg7.I((String) objV4), 144);
                    }
                }
                return jc3Var;
            case 5:
                str7 = jhfVar.A;
                str10 = jhfVar.z;
                str9 = jhfVar.y;
                String str23 = jhfVar.x;
                String str24 = jhfVar.w;
                d26.N(objV4);
                str8 = str23;
                str3 = str24;
                str11 = (String) objV4;
                o4f o4fVar6 = t4fVar.u;
                jhfVar.v = null;
                jhfVar.w = str3;
                jhfVar.x = str8;
                jhfVar.y = str9;
                jhfVar.z = str10;
                jhfVar.A = str7;
                jhfVar.B = str11;
                jhfVar.E = 6;
                objV3 = bf3.v(o4fVar6, jhfVar);
                if (objV3 != jc3Var) {
                    str12 = str11;
                    str13 = str10;
                    str14 = str9;
                    str15 = str3;
                    str16 = str8;
                    objV4 = objV3;
                    return new nui(str15, str16, str14, str13, (String) null, str7, str12, yg7.I((String) objV4), 144);
                }
                return jc3Var;
            case 6:
                String str25 = jhfVar.B;
                str7 = jhfVar.A;
                String str26 = jhfVar.z;
                String str27 = jhfVar.y;
                String str28 = jhfVar.x;
                String str29 = jhfVar.w;
                d26.N(objV4);
                str12 = str25;
                str15 = str29;
                str13 = str26;
                str14 = str27;
                str16 = str28;
                return new nui(str15, str16, str14, str13, (String) null, str7, str12, yg7.I((String) objV4), 144);
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
