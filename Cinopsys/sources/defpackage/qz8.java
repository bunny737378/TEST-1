package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class qz8 implements xyb {
    public final jm8 a;
    public final ao8 b;
    public final rg5 c;
    public final rg5 d;
    public final v4a e;
    public ez8 f;
    public final rji g;
    public final v4a h;
    public final HashMap i;
    public final pe8 j;
    public final pe8 k;

    public qz8(jm8 jm8Var, ao8 ao8Var) {
        jm8Var.getClass();
        ao8Var.getClass();
        this.a = jm8Var;
        this.b = ao8Var;
        ov0 ov0Var = wv0.Companion;
        this.c = jm8Var.j;
        this.d = jm8Var.l;
        this.e = new v4a();
        this.g = new rji(4, 60000L);
        this.h = new v4a();
        this.i = new HashMap();
        this.j = new pe8((byte) 16);
        this.k = new pe8((byte) 16);
    }

    public static void A(pbd pbdVar, String str) throws dyb {
        int i = pbdVar.a;
        if (i == 403 || i == 404) {
            throw new dyb();
        }
        throw new IllegalStateException(("Failed to load " + str + ": HTTP " + i).toString());
    }

    public static boolean x(t79 t79Var) {
        z79 z79VarC = t79Var.c();
        return (z79VarC != null ? e77.i(z79VarC.i(), Boolean.TRUE) : false) && t79Var.b() == null;
    }

    @Override // defpackage.xyb
    public final Object a(String str, xta xtaVar) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:53:0x0120  */
    /* JADX WARN: Code duplicated, block: B:57:0x0138  */
    /* JADX WARN: Code duplicated, block: B:60:0x014b  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f2, code lost:
    
        if (r0 != r11) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xyb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(int r20, int r21, defpackage.la3 r22, java.lang.String r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz8.b(int, int, la3, java.lang.String):java.lang.Object");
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
        return this.d;
    }

    @Override // defpackage.xyb
    public final Object f(int i, String str, String str2, int i2, ja3 ja3Var) {
        return new xe6();
    }

    @Override // defpackage.xyb
    public final Object g(int i, String str, String str2, int i2, ja3 ja3Var) {
        return new xe6();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006f, code lost:
    
        if (r9 != r7) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a8, code lost:
    
        if (r9 == r7) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [nui] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [nui] */
    /* JADX WARN: Type inference failed for: r8v0, types: [qz8] */
    @Override // defpackage.xyb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.la3 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.oz8
            if (r0 == 0) goto L13
            r0 = r9
            oz8 r0 = (defpackage.oz8) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            oz8 r0 = new oz8
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.w
            int r1 = r0.y
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            jc3 r7 = defpackage.jc3.q
            if (r1 == 0) goto L47
            if (r1 == r5) goto L43
            if (r1 == r4) goto L3d
            if (r1 == r3) goto L38
            if (r1 != r2) goto L32
            defpackage.d26.N(r9)
            goto Lab
        L32:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r6
        L38:
            defpackage.d26.N(r9)
            goto La0
        L3d:
            nui r1 = r0.v
            defpackage.d26.N(r9)     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> Laf
            goto L71
        L43:
            defpackage.d26.N(r9)
            goto L52
        L47:
            defpackage.d26.N(r9)
            r0.y = r5
            java.lang.Object r9 = r8.u(r0)
            if (r9 == r7) goto Laa
        L52:
            r1 = r9
            nui r1 = (defpackage.nui) r1
            if (r1 == 0) goto L5c
            java.lang.String r9 = r1.d()
            goto L5d
        L5c:
            r9 = r6
        L5d:
            if (r1 == 0) goto Lb1
            java.lang.String r5 = r1.c()
            if (r5 != 0) goto Lb1
            if (r9 == 0) goto Lb1
            r0.v = r1     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> Laf
            r0.y = r4     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> Laf
            java.lang.Object r9 = r8.v(r9, r0)     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> Laf
            if (r9 == r7) goto Laa
        L71:
            r4 = r9
            pbd r4 = (defpackage.pbd) r4     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> Laf
            boolean r4 = r4.a()     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> Laf
            if (r4 != 0) goto L7b
            r9 = r6
        L7b:
            pbd r9 = (defpackage.pbd) r9     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> Laf
            if (r9 == 0) goto L90
            java.lang.Object r9 = r9.d     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> Laf
            t79 r9 = (defpackage.t79) r9     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> Laf
            if (r9 == 0) goto L90
            z79 r9 = r9.c()     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> Laf
            if (r9 == 0) goto L90
            java.lang.String r9 = r9.b()     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> Laf
            goto L91
        L90:
            r9 = r6
        L91:
            if (r9 == 0) goto Lb1
            r0.v = r6
            r0.y = r3
            jm8 r1 = r8.a
            r3 = 0
            java.lang.Object r9 = r1.f(r0, r9, r6, r3)
            if (r9 == r7) goto Laa
        La0:
            r0.v = r6
            r0.y = r2
            java.lang.Object r9 = r8.u(r0)
            if (r9 != r7) goto Lab
        Laa:
            return r7
        Lab:
            r1 = r9
            nui r1 = (defpackage.nui) r1
            goto Lb1
        Laf:
            r8 = move-exception
            throw r8
        Lb1:
            if (r1 != 0) goto Lbf
            java.lang.Exception r8 = new java.lang.Exception
            java.lang.String r9 = "MDBList identity not available"
            r8.<init>(r9)
            acd r1 = new acd
            r1.<init>(r8)
        Lbf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz8.i(la3):java.lang.Object");
    }

    @Override // defpackage.xyb
    public final Object j(String str, ja3 ja3Var) {
        ArrayList arrayList = null;
        return new i3j(arrayList, arrayList, 7);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:57:0x0123  */
    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    /* JADX WARN: Code duplicated, block: B:62:0x017b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0188  */
    /* JADX WARN: Code duplicated, block: B:67:0x018e  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:87:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x01d7 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0092, code lost:
    
        if (z(r22, r4) == r12) goto L78;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xyb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(int r19, int r20, defpackage.la3 r21, java.lang.String r22, java.lang.String r23) throws defpackage.dyb {
        /*
            Method dump skipped, instruction units count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz8.k(int, int, la3, java.lang.String, java.lang.String):java.lang.Object");
    }

    @Override // defpackage.xyb
    public final Object m(int i, String str, String str2, int i2, ja3 ja3Var) {
        return new xe6();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.xyb
    public final Object n(String str, ja3 ja3Var) throws Throwable {
        kz8 kz8Var;
        w79 w79VarB;
        Integer numE;
        Integer numD;
        Integer numA;
        Integer numD2;
        Integer numB;
        if (ja3Var instanceof kz8) {
            kz8Var = (kz8) ja3Var;
            int i = kz8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                kz8Var.x = i - Integer.MIN_VALUE;
            } else {
                kz8Var = new kz8(this, (la3) ja3Var);
            }
        } else {
            kz8Var = new kz8(this, (la3) ja3Var);
        }
        Object objV = kz8Var.v;
        int i2 = kz8Var.x;
        try {
            if (i2 == 0) {
                d26.N(objV);
                kz8Var.x = 1;
                objV = v(str, kz8Var);
                Object obj = jc3.q;
                if (objV == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objV);
            }
            pbd pbdVar = (pbd) objV;
            t79 t79Var = (t79) pbdVar.d;
            if (pbdVar.a()) {
                if (t79Var == null) {
                    w79VarB = null;
                } else if (!x(t79Var)) {
                    w79VarB = t79Var.b();
                }
                z79 z79VarC = t79Var != null ? t79Var.c() : null;
                return new uui(new h3j(0, 0, 0, (w79VarB == null || (numB = w79VarB.b()) == null) ? 0 : numB.intValue(), (w79VarB == null || (numD2 = w79VarB.d()) == null) ? 0 : numD2.intValue(), (w79VarB == null || (numA = w79VarB.a()) == null) ? 0 : numA.intValue(), 23, 0), (z79VarC == null || (numD = z79VarC.d()) == null) ? 0 : numD.intValue(), (z79VarC == null || (numE = z79VarC.e()) == null) ? 0 : numE.intValue(), 0, null, (z79VarC != null ? z79VarC.d() : null) != null, (z79VarC != null ? z79VarC.e() : null) != null, w79VarB != null ? w79VarB.c() : null, 24);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // defpackage.xyb
    public final Object o(String str, ja3 ja3Var) {
        return new y7j(3, (ArrayList) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // defpackage.xyb
    public final Object r(String str, ja3 ja3Var) {
        iz8 iz8Var;
        if (ja3Var instanceof iz8) {
            iz8Var = (iz8) ja3Var;
            int i = iz8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                iz8Var.x = i - Integer.MIN_VALUE;
            } else {
                iz8Var = new iz8(this, (la3) ja3Var);
            }
        } else {
            iz8Var = new iz8(this, (la3) ja3Var);
        }
        Object objV = iz8Var.v;
        int i2 = iz8Var.x;
        try {
            if (i2 == 0) {
                d26.N(objV);
                iz8Var.x = 1;
                objV = v(str, iz8Var);
                Object obj = jc3.q;
                if (objV == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objV);
            }
            pbd pbdVar = (pbd) objV;
            boolean zA = pbdVar.a();
            int i3 = pbdVar.a;
            Object obj2 = pbdVar.d;
            if (!zA) {
                if (i3 == 404) {
                    return new acd(new svb());
                }
                return new acd(new Exception("Failed to load profile: HTTP " + i3));
            }
            t79 t79Var = (t79) obj2;
            z79 z79VarC = t79Var != null ? t79Var.c() : null;
            String strH = z79VarC != null ? z79VarC.h() : null;
            if (strH == null) {
                return new acd(new Exception("Empty profile response"));
            }
            String strC = z79VarC.c();
            t79 t79Var2 = (t79) obj2;
            return new sui(strH, strC == null ? strH : strC, z79VarC.a(), strH, t79Var2 != null && x(t79Var2), false, z79VarC.b(), z79VarC.g(), null, null, e77.i(z79VarC.f(), Boolean.TRUE), 30496);
        } catch (Exception e) {
            return new acd(e);
        }
    }

    @Override // defpackage.xyb
    public final rg5 s() {
        return this.c;
    }

    @Override // defpackage.xyb
    public final Object t(int i, String str, String str2, int i2, ja3 ja3Var) {
        return new xe6();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0093  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a0 A[PHI: r1 r3
      0x00a0: PHI (r1v7 java.lang.Object) = (r1v6 java.lang.Object), (r1v1 java.lang.Object) binds: [B:25:0x009e, B:17:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r3v4 java.lang.String) = (r3v3 java.lang.String), (r3v5 java.lang.String) binds: [B:25:0x009e, B:17:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ce A[PHI: r1 r3 r6 r7 r8
      0x00ce: PHI (r1v13 java.lang.Object) = (r1v12 java.lang.Object), (r1v1 java.lang.Object) binds: [B:30:0x00cc, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r3v9 java.lang.String) = (r3v6 java.lang.String), (r3v11 java.lang.String) binds: [B:30:0x00cc, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r6v6 java.lang.String) = (r6v4 java.lang.String), (r6v8 java.lang.String) binds: [B:30:0x00cc, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r7v5 java.lang.String) = (r7v2 java.lang.String), (r7v7 java.lang.String) binds: [B:30:0x00cc, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r8v4 java.lang.String) = (r8v1 java.lang.String), (r8v5 java.lang.String) binds: [B:30:0x00cc, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:37:0x010b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.xyb
    public final Object u(ja3 ja3Var) {
        lz8 lz8Var;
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
        if (ja3Var instanceof lz8) {
            lz8Var = (lz8) ja3Var;
            int i = lz8Var.E;
            if ((i & Integer.MIN_VALUE) != 0) {
                lz8Var.E = i - Integer.MIN_VALUE;
            } else {
                lz8Var = new lz8(this, ja3Var);
            }
        } else {
            lz8Var = new lz8(this, ja3Var);
        }
        Object objV4 = lz8Var.C;
        int i2 = lz8Var.E;
        jm8 jm8Var = this.a;
        jc3 jc3Var = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objV4);
                rg5 rg5Var = jm8Var.k;
                lz8Var.E = 1;
                objV4 = bf3.v(rg5Var, lz8Var);
                if (objV4 != jc3Var) {
                    str = (String) objV4;
                    if (str == null) {
                        return null;
                    }
                    rg5 rg5Var2 = jm8Var.l;
                    lz8Var.v = str;
                    lz8Var.E = 2;
                    objV4 = bf3.v(rg5Var2, lz8Var);
                    if (objV4 != jc3Var) {
                        str2 = (String) objV4;
                        rg5 rg5Var3 = jm8Var.j;
                        lz8Var.v = str;
                        lz8Var.w = str2;
                        lz8Var.x = str;
                        lz8Var.E = 3;
                        objV = bf3.v(rg5Var3, lz8Var);
                        if (objV != jc3Var) {
                            str3 = str2;
                            str4 = str;
                            objV4 = objV;
                            str5 = (String) objV4;
                            rg5 rg5Var4 = jm8Var.l;
                            lz8Var.v = null;
                            lz8Var.w = str3;
                            lz8Var.x = str4;
                            lz8Var.y = str5;
                            lz8Var.z = str;
                            lz8Var.E = 4;
                            objV4 = bf3.v(rg5Var4, lz8Var);
                            if (objV4 != jc3Var) {
                                str6 = (String) objV4;
                                rg5 rg5Var5 = jm8Var.m;
                                lz8Var.v = null;
                                lz8Var.w = str3;
                                lz8Var.x = str4;
                                lz8Var.y = str5;
                                lz8Var.z = str;
                                lz8Var.A = str6;
                                lz8Var.E = 5;
                                objV2 = bf3.v(rg5Var5, lz8Var);
                                if (objV2 != jc3Var) {
                                    String str17 = str;
                                    str7 = str6;
                                    objV4 = objV2;
                                    str8 = str4;
                                    str9 = str5;
                                    str10 = str17;
                                    str11 = (String) objV4;
                                    rg5 rg5Var6 = jm8Var.o;
                                    lz8Var.v = null;
                                    lz8Var.w = str3;
                                    lz8Var.x = str8;
                                    lz8Var.y = str9;
                                    lz8Var.z = str10;
                                    lz8Var.A = str7;
                                    lz8Var.B = str11;
                                    lz8Var.E = 6;
                                    objV3 = bf3.v(rg5Var6, lz8Var);
                                    if (objV3 != jc3Var) {
                                        str12 = str11;
                                        str13 = str10;
                                        str14 = str9;
                                        str15 = str3;
                                        str16 = str8;
                                        objV4 = objV3;
                                        return new nui(str15, str16, str14, str13, str7, str12, (String) null, yg7.I((String) objV4), 192);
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
                rg5 rg5Var7 = jm8Var.l;
                lz8Var.v = str;
                lz8Var.E = 2;
                objV4 = bf3.v(rg5Var7, lz8Var);
                if (objV4 != jc3Var) {
                    str2 = (String) objV4;
                    rg5 rg5Var8 = jm8Var.j;
                    lz8Var.v = str;
                    lz8Var.w = str2;
                    lz8Var.x = str;
                    lz8Var.E = 3;
                    objV = bf3.v(rg5Var8, lz8Var);
                    if (objV != jc3Var) {
                        str3 = str2;
                        str4 = str;
                        objV4 = objV;
                        str5 = (String) objV4;
                        rg5 rg5Var9 = jm8Var.l;
                        lz8Var.v = null;
                        lz8Var.w = str3;
                        lz8Var.x = str4;
                        lz8Var.y = str5;
                        lz8Var.z = str;
                        lz8Var.E = 4;
                        objV4 = bf3.v(rg5Var9, lz8Var);
                        if (objV4 != jc3Var) {
                            str6 = (String) objV4;
                            rg5 rg5Var10 = jm8Var.m;
                            lz8Var.v = null;
                            lz8Var.w = str3;
                            lz8Var.x = str4;
                            lz8Var.y = str5;
                            lz8Var.z = str;
                            lz8Var.A = str6;
                            lz8Var.E = 5;
                            objV2 = bf3.v(rg5Var10, lz8Var);
                            if (objV2 != jc3Var) {
                                String str18 = str;
                                str7 = str6;
                                objV4 = objV2;
                                str8 = str4;
                                str9 = str5;
                                str10 = str18;
                                str11 = (String) objV4;
                                rg5 rg5Var11 = jm8Var.o;
                                lz8Var.v = null;
                                lz8Var.w = str3;
                                lz8Var.x = str8;
                                lz8Var.y = str9;
                                lz8Var.z = str10;
                                lz8Var.A = str7;
                                lz8Var.B = str11;
                                lz8Var.E = 6;
                                objV3 = bf3.v(rg5Var11, lz8Var);
                                if (objV3 != jc3Var) {
                                    str12 = str11;
                                    str13 = str10;
                                    str14 = str9;
                                    str15 = str3;
                                    str16 = str8;
                                    objV4 = objV3;
                                    return new nui(str15, str16, str14, str13, str7, str12, (String) null, yg7.I((String) objV4), 192);
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 2:
                str = lz8Var.v;
                d26.N(objV4);
                str2 = (String) objV4;
                rg5 rg5Var12 = jm8Var.j;
                lz8Var.v = str;
                lz8Var.w = str2;
                lz8Var.x = str;
                lz8Var.E = 3;
                objV = bf3.v(rg5Var12, lz8Var);
                if (objV != jc3Var) {
                    str3 = str2;
                    str4 = str;
                    objV4 = objV;
                    str5 = (String) objV4;
                    rg5 rg5Var13 = jm8Var.l;
                    lz8Var.v = null;
                    lz8Var.w = str3;
                    lz8Var.x = str4;
                    lz8Var.y = str5;
                    lz8Var.z = str;
                    lz8Var.E = 4;
                    objV4 = bf3.v(rg5Var13, lz8Var);
                    if (objV4 != jc3Var) {
                        str6 = (String) objV4;
                        rg5 rg5Var14 = jm8Var.m;
                        lz8Var.v = null;
                        lz8Var.w = str3;
                        lz8Var.x = str4;
                        lz8Var.y = str5;
                        lz8Var.z = str;
                        lz8Var.A = str6;
                        lz8Var.E = 5;
                        objV2 = bf3.v(rg5Var14, lz8Var);
                        if (objV2 != jc3Var) {
                            String str19 = str;
                            str7 = str6;
                            objV4 = objV2;
                            str8 = str4;
                            str9 = str5;
                            str10 = str19;
                            str11 = (String) objV4;
                            rg5 rg5Var15 = jm8Var.o;
                            lz8Var.v = null;
                            lz8Var.w = str3;
                            lz8Var.x = str8;
                            lz8Var.y = str9;
                            lz8Var.z = str10;
                            lz8Var.A = str7;
                            lz8Var.B = str11;
                            lz8Var.E = 6;
                            objV3 = bf3.v(rg5Var15, lz8Var);
                            if (objV3 != jc3Var) {
                                str12 = str11;
                                str13 = str10;
                                str14 = str9;
                                str15 = str3;
                                str16 = str8;
                                objV4 = objV3;
                                return new nui(str15, str16, str14, str13, str7, str12, (String) null, yg7.I((String) objV4), 192);
                            }
                        }
                    }
                }
                return jc3Var;
            case 3:
                String str20 = lz8Var.x;
                String str21 = lz8Var.w;
                String str22 = lz8Var.v;
                d26.N(objV4);
                str4 = str20;
                str = str22;
                str3 = str21;
                str5 = (String) objV4;
                rg5 rg5Var16 = jm8Var.l;
                lz8Var.v = null;
                lz8Var.w = str3;
                lz8Var.x = str4;
                lz8Var.y = str5;
                lz8Var.z = str;
                lz8Var.E = 4;
                objV4 = bf3.v(rg5Var16, lz8Var);
                if (objV4 != jc3Var) {
                    str6 = (String) objV4;
                    rg5 rg5Var17 = jm8Var.m;
                    lz8Var.v = null;
                    lz8Var.w = str3;
                    lz8Var.x = str4;
                    lz8Var.y = str5;
                    lz8Var.z = str;
                    lz8Var.A = str6;
                    lz8Var.E = 5;
                    objV2 = bf3.v(rg5Var17, lz8Var);
                    if (objV2 != jc3Var) {
                        String str110 = str;
                        str7 = str6;
                        objV4 = objV2;
                        str8 = str4;
                        str9 = str5;
                        str10 = str110;
                        str11 = (String) objV4;
                        rg5 rg5Var18 = jm8Var.o;
                        lz8Var.v = null;
                        lz8Var.w = str3;
                        lz8Var.x = str8;
                        lz8Var.y = str9;
                        lz8Var.z = str10;
                        lz8Var.A = str7;
                        lz8Var.B = str11;
                        lz8Var.E = 6;
                        objV3 = bf3.v(rg5Var18, lz8Var);
                        if (objV3 != jc3Var) {
                            str12 = str11;
                            str13 = str10;
                            str14 = str9;
                            str15 = str3;
                            str16 = str8;
                            objV4 = objV3;
                            return new nui(str15, str16, str14, str13, str7, str12, (String) null, yg7.I((String) objV4), 192);
                        }
                    }
                }
                return jc3Var;
            case 4:
                str = lz8Var.z;
                str5 = lz8Var.y;
                str4 = lz8Var.x;
                str3 = lz8Var.w;
                d26.N(objV4);
                str6 = (String) objV4;
                rg5 rg5Var19 = jm8Var.m;
                lz8Var.v = null;
                lz8Var.w = str3;
                lz8Var.x = str4;
                lz8Var.y = str5;
                lz8Var.z = str;
                lz8Var.A = str6;
                lz8Var.E = 5;
                objV2 = bf3.v(rg5Var19, lz8Var);
                if (objV2 != jc3Var) {
                    String str111 = str;
                    str7 = str6;
                    objV4 = objV2;
                    str8 = str4;
                    str9 = str5;
                    str10 = str111;
                    str11 = (String) objV4;
                    rg5 rg5Var110 = jm8Var.o;
                    lz8Var.v = null;
                    lz8Var.w = str3;
                    lz8Var.x = str8;
                    lz8Var.y = str9;
                    lz8Var.z = str10;
                    lz8Var.A = str7;
                    lz8Var.B = str11;
                    lz8Var.E = 6;
                    objV3 = bf3.v(rg5Var110, lz8Var);
                    if (objV3 != jc3Var) {
                        str12 = str11;
                        str13 = str10;
                        str14 = str9;
                        str15 = str3;
                        str16 = str8;
                        objV4 = objV3;
                        return new nui(str15, str16, str14, str13, str7, str12, (String) null, yg7.I((String) objV4), 192);
                    }
                }
                return jc3Var;
            case 5:
                str7 = lz8Var.A;
                str10 = lz8Var.z;
                str9 = lz8Var.y;
                String str23 = lz8Var.x;
                String str24 = lz8Var.w;
                d26.N(objV4);
                str8 = str23;
                str3 = str24;
                str11 = (String) objV4;
                rg5 rg5Var111 = jm8Var.o;
                lz8Var.v = null;
                lz8Var.w = str3;
                lz8Var.x = str8;
                lz8Var.y = str9;
                lz8Var.z = str10;
                lz8Var.A = str7;
                lz8Var.B = str11;
                lz8Var.E = 6;
                objV3 = bf3.v(rg5Var111, lz8Var);
                if (objV3 != jc3Var) {
                    str12 = str11;
                    str13 = str10;
                    str14 = str9;
                    str15 = str3;
                    str16 = str8;
                    objV4 = objV3;
                    return new nui(str15, str16, str14, str13, str7, str12, (String) null, yg7.I((String) objV4), 192);
                }
                return jc3Var;
            case 6:
                String str25 = lz8Var.B;
                str7 = lz8Var.A;
                String str26 = lz8Var.z;
                String str27 = lz8Var.y;
                String str28 = lz8Var.x;
                String str29 = lz8Var.w;
                d26.N(objV4);
                str12 = str25;
                str15 = str29;
                str13 = str26;
                str14 = str27;
                str16 = str28;
                return new nui(str15, str16, str14, str13, str7, str12, (String) null, yg7.I((String) objV4), 192);
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b2 A[Catch: all -> 0x00bf, TryCatch #1 {all -> 0x00bf, blocks: (B:14:0x002f, B:36:0x00a9, B:38:0x00b2, B:39:0x00b9), top: B:50:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object v(String str, la3 la3Var) throws Throwable {
        fz8 fz8Var;
        v4a v4aVar;
        Throwable th;
        v4a v4aVar2;
        String str2;
        long j;
        pbd pbdVar;
        if (la3Var instanceof fz8) {
            fz8Var = (fz8) la3Var;
            int i = fz8Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                fz8Var.A = i - Integer.MIN_VALUE;
            } else {
                fz8Var = new fz8(this, la3Var);
            }
        } else {
            fz8Var = new fz8(this, la3Var);
        }
        fz8 fz8Var2 = fz8Var;
        Object obj = fz8Var2.y;
        int i2 = fz8Var2.A;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                fz8Var2.v = str;
                v4aVar = this.e;
                fz8Var2.w = v4aVar;
                fz8Var2.A = 1;
                if (v4aVar.c(fz8Var2) != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = fz8Var2.x;
                v4aVar2 = fz8Var2.w;
                str2 = fz8Var2.v;
                try {
                    d26.N(obj);
                    pbdVar = (pbd) obj;
                    if (pbdVar.a()) {
                        this.f = new ez8(str2, j, pbdVar);
                    }
                    pbd pbdVar2 = (pbd) obj;
                    v4aVar2.g(null);
                    return pbdVar2;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4a v4aVar3 = fz8Var2.w;
            String str3 = fz8Var2.v;
            d26.N(obj);
            v4aVar = v4aVar3;
            str = str3;
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            ez8 ez8Var = this.f;
            if (ez8Var != null) {
                if (!e77.i(ez8Var.c(), str) || jA - ez8Var.a() >= 10000) {
                    ez8Var = null;
                }
                if (ez8Var != null) {
                    pbd pbdVarB = ez8Var.b();
                    v4aVar.g(null);
                    return pbdVarB;
                }
            }
            ao8 ao8Var = this.b;
            fz8Var2.v = str;
            fz8Var2.w = v4aVar;
            fz8Var2.x = jA;
            fz8Var2.A = 2;
            bm2 bm2Var = ao8Var.a;
            Object objE = bm2Var.e(qo6.b, "users/{username}", new bf6(str, (byte) 17), new df7(bm2Var, (byte) 21), fz8Var2);
            if (objE != jc3Var) {
                str2 = str;
                v4aVar2 = v4aVar;
                obj = objE;
                j = jA;
                pbdVar = (pbd) obj;
                if (pbdVar.a()) {
                    this.f = new ez8(str2, j, pbdVar);
                }
                pbd pbdVar3 = (pbd) obj;
                v4aVar2.g(null);
                return pbdVar3;
            }
            return jc3Var;
        } catch (Throwable th3) {
            th = th3;
            v4aVar2 = v4aVar;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:105:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:106:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:113:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0276 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0132  */
    /* JADX WARN: Code duplicated, block: B:37:0x0134  */
    /* JADX WARN: Code duplicated, block: B:39:0x0150  */
    /* JADX WARN: Code duplicated, block: B:42:0x0170 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:0x0184  */
    /* JADX WARN: Code duplicated, block: B:50:0x018c  */
    /* JADX WARN: Code duplicated, block: B:54:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:57:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:59:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:68:0x0214  */
    /* JADX WARN: Code duplicated, block: B:71:0x0219  */
    /* JADX WARN: Code duplicated, block: B:72:0x021e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0221  */
    /* JADX WARN: Code duplicated, block: B:78:0x0231  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x023f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0255  */
    /* JADX WARN: Code duplicated, block: B:86:0x0265  */
    /* JADX WARN: Code duplicated, block: B:89:0x027d  */
    /* JADX WARN: Code duplicated, block: B:93:0x028b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x01e3 -> B:55:0x01ea). Please report as a decompilation issue!!! */
    public final Object w(String str, Set set, int i, int i2, Set set2, la3 la3Var) {
        jz8 jz8Var;
        Set set3;
        Set set4;
        String str2;
        int i3;
        int iU;
        String strR0;
        String str3;
        Object objI;
        int i4;
        int i5;
        Set set5;
        int i6;
        String str4;
        String str5;
        String str6;
        String str7;
        t79 t79Var;
        Set set6;
        int i7;
        int i8;
        String str8;
        int i9;
        int i10;
        int i11;
        String str9;
        String str10;
        jz8 jz8Var2;
        Object objE;
        Set set7;
        int i12;
        String str11;
        pbd pbdVar;
        c89 c89Var;
        c89 c89Var2;
        String strB;
        List listA;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        int size;
        int i13;
        ArrayList arrayList3;
        int i14;
        int i15;
        String str12;
        src srcVar;
        String str13;
        src srcVarR;
        dy8 dy8VarB;
        dy8 dy8VarB2;
        int i16;
        qz8 qz8Var = this;
        int i17 = i;
        if (la3Var instanceof jz8) {
            jz8Var = (jz8) la3Var;
            int i18 = jz8Var.J;
            if ((i18 & Integer.MIN_VALUE) != 0) {
                jz8Var.J = i18 - Integer.MIN_VALUE;
            } else {
                jz8Var = new jz8(qz8Var, la3Var);
            }
        } else {
            jz8Var = new jz8(qz8Var, la3Var);
        }
        Object obj = jz8Var.H;
        int i19 = jz8Var.J;
        mp4 mp4Var = mp4.q;
        pe8 pe8Var = qz8Var.k;
        jc3 jc3Var = jc3.q;
        if (i19 == 0) {
            d26.N(obj);
            if (i17 <= 1) {
                jz8Var.v = str;
                jz8Var.w = set;
                jz8Var.x = set2;
                jz8Var.C = i17;
                jz8Var.D = i2;
                jz8Var.J = 1;
                Object objV = qz8Var.v(str, jz8Var);
                if (objV != jc3Var) {
                    set3 = set;
                    str2 = str;
                    i3 = i2;
                    obj = objV;
                    set4 = set2;
                }
            } else {
                set3 = set;
                set4 = set2;
                str2 = str;
                i3 = i2;
                iU = zsk.u(i3, 1, 100);
                strR0 = ql2.R0(set3, ",", null, null, new or4(qz8Var, (byte) 29), 30);
                str3 = str2 + "|" + strR0 + "|" + iU;
                if (i17 <= 1) {
                    str7 = null;
                    if (i17 <= 1) {
                    }
                    set6 = set4;
                    if (set6 != null) {
                        i7 = 1;
                    } else {
                        i7 = 1;
                    }
                    i8 = i7 ^ 1;
                    str8 = str7;
                    i9 = i3;
                    i10 = 0;
                    jz8Var.v = str2;
                    jz8Var.w = null;
                    jz8Var.x = set4;
                    jz8Var.y = strR0;
                    jz8Var.z = str3;
                    jz8Var.A = null;
                    jz8Var.B = null;
                    jz8Var.C = i17;
                    jz8Var.D = i9;
                    jz8Var.E = iU;
                    jz8Var.F = i8;
                    jz8Var.G = i10;
                    jz8Var.J = 3;
                    bm2 bm2Var = qz8Var.b.a;
                    i11 = iU;
                    str9 = strR0;
                    str10 = str2;
                    jz8Var2 = jz8Var;
                    objE = bm2Var.e(qo6.b, "users/{username}/ratings", new yn8(str10, str8, i11, str9, (byte) 0), new df7(bm2Var, (byte) 22), jz8Var2);
                    if (objE != jc3Var) {
                        set7 = set4;
                        i12 = i11;
                        str11 = str9;
                        jz8Var = jz8Var2;
                        str2 = str10;
                        obj = objE;
                        pbdVar = (pbd) obj;
                        if (!pbdVar.a()) {
                            A(pbdVar, "ratings");
                            throw null;
                        }
                        c89Var = (c89) pbdVar.d;
                        if (c89Var == null) {
                            c89Var2 = c89Var;
                        } else {
                            c89Var2 = c89Var;
                        }
                        strB = null;
                        if (c89Var2 != null) {
                            listA = c89Var2.a();
                        } else {
                            listA = null;
                        }
                        if (listA == null) {
                            listA = mp4Var;
                        }
                        arrayList = new ArrayList();
                        it = listA.iterator();
                        while (it.hasNext()) {
                            Iterator it2 = it;
                            srcVarR = ck7.r((i39) it.next());
                            if (srcVarR != null) {
                                arrayList.add(srcVarR);
                            }
                            it = it2;
                        }
                        arrayList2 = new ArrayList();
                        int i20 = i10;
                        size = arrayList.size();
                        mp4 mp4Var2 = mp4Var;
                        i13 = 0;
                        while (i13 < size) {
                            int i21 = size;
                            Object obj2 = arrayList.get(i13);
                            int i22 = i13 + 1;
                            srcVar = (src) obj2;
                            if (i8 != 0) {
                                str13 = str11;
                                if (!set7.contains(new Integer(srcVar.d()))) {
                                }
                                size = i21;
                                i13 = i22;
                                str11 = str13;
                            } else {
                                str13 = str11;
                            }
                            arrayList2.add(obj2);
                            size = i21;
                            i13 = i22;
                            str11 = str13;
                        }
                        String str14 = str11;
                        i10 = i20 + 1;
                        if (i8 != 0) {
                        }
                        jz8Var.v = null;
                        jz8Var.w = null;
                        jz8Var.x = null;
                        jz8Var.y = null;
                        jz8Var.z = null;
                        jz8Var.A = arrayList2;
                        jz8Var.B = strB;
                        jz8Var.C = i17;
                        jz8Var.D = i9;
                        jz8Var.E = i12;
                        jz8Var.F = i8;
                        jz8Var.G = i10;
                        jz8Var.J = 4;
                        if (pe8Var.F(i17, jz8Var, str3, strB) != jc3Var) {
                            int i23 = i12;
                            arrayList3 = arrayList2;
                            i14 = i23;
                            i15 = i17;
                            str12 = strB;
                            if (str12 != null) {
                                i16 = i15 + 1;
                            } else {
                                i16 = i15;
                            }
                            return new z2b(arrayList3, new b3b(i15, i14, i16, arrayList3.size() + ((i15 - 1) * i14)));
                        }
                    }
                } else {
                    jz8Var.v = str2;
                    jz8Var.w = null;
                    jz8Var.x = set4;
                    jz8Var.y = strR0;
                    jz8Var.z = str3;
                    jz8Var.C = i17;
                    jz8Var.D = i3;
                    jz8Var.E = iU;
                    jz8Var.J = 2;
                    objI = pe8Var.i(i17, jz8Var, str3);
                    if (objI != jc3Var) {
                        int i24 = i17;
                        i4 = i3;
                        i5 = iU;
                        obj = objI;
                        set5 = set4;
                        i6 = i24;
                        String str15 = str2;
                        str4 = strR0;
                        str5 = str3;
                        str6 = str15;
                        String str16 = (String) obj;
                        iU = i5;
                        i3 = i4;
                        i17 = i6;
                        set4 = set5;
                        str7 = str16;
                        String str17 = str6;
                        str3 = str5;
                        strR0 = str4;
                        str2 = str17;
                        if (i17 <= 1) {
                        }
                        set6 = set4;
                        if (set6 != null) {
                            i7 = 1;
                        } else {
                            i7 = 1;
                        }
                        i8 = i7 ^ 1;
                        str8 = str7;
                        i9 = i3;
                        i10 = 0;
                        jz8Var.v = str2;
                        jz8Var.w = null;
                        jz8Var.x = set4;
                        jz8Var.y = strR0;
                        jz8Var.z = str3;
                        jz8Var.A = null;
                        jz8Var.B = null;
                        jz8Var.C = i17;
                        jz8Var.D = i9;
                        jz8Var.E = iU;
                        jz8Var.F = i8;
                        jz8Var.G = i10;
                        jz8Var.J = 3;
                        bm2 bm2Var2 = qz8Var.b.a;
                        i11 = iU;
                        str9 = strR0;
                        str10 = str2;
                        jz8Var2 = jz8Var;
                        objE = bm2Var2.e(qo6.b, "users/{username}/ratings", new yn8(str10, str8, i11, str9, (byte) 0), new df7(bm2Var2, (byte) 22), jz8Var2);
                        if (objE != jc3Var) {
                            set7 = set4;
                            i12 = i11;
                            str11 = str9;
                            jz8Var = jz8Var2;
                            str2 = str10;
                            obj = objE;
                            pbdVar = (pbd) obj;
                            if (!pbdVar.a()) {
                                A(pbdVar, "ratings");
                                throw null;
                            }
                            c89Var = (c89) pbdVar.d;
                            if (c89Var == null) {
                                c89Var2 = c89Var;
                            } else {
                                c89Var2 = c89Var;
                            }
                            strB = null;
                            if (c89Var2 != null) {
                                listA = c89Var2.a();
                            } else {
                                listA = null;
                            }
                            if (listA == null) {
                                listA = mp4Var;
                            }
                            arrayList = new ArrayList();
                            it = listA.iterator();
                            while (it.hasNext()) {
                                Iterator it3 = it;
                                srcVarR = ck7.r((i39) it.next());
                                if (srcVarR != null) {
                                    arrayList.add(srcVarR);
                                }
                                it = it3;
                            }
                            arrayList2 = new ArrayList();
                            int i25 = i10;
                            size = arrayList.size();
                            mp4 mp4Var3 = mp4Var;
                            i13 = 0;
                            while (i13 < size) {
                                int i26 = size;
                                Object obj3 = arrayList.get(i13);
                                int i27 = i13 + 1;
                                srcVar = (src) obj3;
                                if (i8 != 0) {
                                    str13 = str11;
                                    if (!set7.contains(new Integer(srcVar.d()))) {
                                    }
                                    size = i26;
                                    i13 = i27;
                                    str11 = str13;
                                } else {
                                    str13 = str11;
                                }
                                arrayList2.add(obj3);
                                size = i26;
                                i13 = i27;
                                str11 = str13;
                            }
                            String str18 = str11;
                            i10 = i25 + 1;
                            if (i8 != 0) {
                            }
                            jz8Var.v = null;
                            jz8Var.w = null;
                            jz8Var.x = null;
                            jz8Var.y = null;
                            jz8Var.z = null;
                            jz8Var.A = arrayList2;
                            jz8Var.B = strB;
                            jz8Var.C = i17;
                            jz8Var.D = i9;
                            jz8Var.E = i12;
                            jz8Var.F = i8;
                            jz8Var.G = i10;
                            jz8Var.J = 4;
                            if (pe8Var.F(i17, jz8Var, str3, strB) != jc3Var) {
                                int i28 = i12;
                                arrayList3 = arrayList2;
                                i14 = i28;
                                i15 = i17;
                                str12 = strB;
                                if (str12 != null) {
                                    i16 = i15 + 1;
                                } else {
                                    i16 = i15;
                                }
                                return new z2b(arrayList3, new b3b(i15, i14, i16, arrayList3.size() + ((i15 - 1) * i14)));
                            }
                        }
                    }
                }
            }
            return jc3Var;
        }
        if (i19 == 1) {
            i3 = jz8Var.D;
            i17 = jz8Var.C;
            set4 = jz8Var.x;
            set3 = jz8Var.w;
            str2 = jz8Var.v;
            d26.N(obj);
        } else {
            if (i19 == 2) {
                i5 = jz8Var.E;
                i4 = jz8Var.D;
                i6 = jz8Var.C;
                str5 = jz8Var.z;
                str4 = jz8Var.y;
                set5 = jz8Var.x;
                Set set8 = jz8Var.w;
                str6 = jz8Var.v;
                d26.N(obj);
                String str19 = (String) obj;
                iU = i5;
                i3 = i4;
                i17 = i6;
                set4 = set5;
                str7 = str19;
                String str110 = str6;
                str3 = str5;
                strR0 = str4;
                str2 = str110;
                if (i17 <= 1 && str7 == null) {
                    return new z2b(mp4Var, new b3b(i17, i3, 1, 0));
                }
                set6 = set4;
                if (set6 != null || set6.isEmpty()) {
                    i7 = 1;
                } else {
                    i7 = 0;
                }
                i8 = i7 ^ 1;
                str8 = str7;
                i9 = i3;
                i10 = 0;
                jz8Var.v = str2;
                jz8Var.w = null;
                jz8Var.x = set4;
                jz8Var.y = strR0;
                jz8Var.z = str3;
                jz8Var.A = null;
                jz8Var.B = null;
                jz8Var.C = i17;
                jz8Var.D = i9;
                jz8Var.E = iU;
                jz8Var.F = i8;
                jz8Var.G = i10;
                jz8Var.J = 3;
                bm2 bm2Var3 = qz8Var.b.a;
                i11 = iU;
                str9 = strR0;
                str10 = str2;
                jz8Var2 = jz8Var;
                objE = bm2Var3.e(qo6.b, "users/{username}/ratings", new yn8(str10, str8, i11, str9, (byte) 0), new df7(bm2Var3, (byte) 22), jz8Var2);
                if (objE != jc3Var) {
                    set7 = set4;
                    i12 = i11;
                    str11 = str9;
                    jz8Var = jz8Var2;
                    str2 = str10;
                    obj = objE;
                    pbdVar = (pbd) obj;
                    if (!pbdVar.a()) {
                        A(pbdVar, "ratings");
                        throw null;
                    }
                    c89Var = (c89) pbdVar.d;
                    if (c89Var == null) {
                        c89Var2 = c89Var;
                    } else {
                        c89Var2 = c89Var;
                    }
                    strB = null;
                    if (c89Var2 != null) {
                        listA = c89Var2.a();
                    } else {
                        listA = null;
                    }
                    if (listA == null) {
                        listA = mp4Var;
                    }
                    arrayList = new ArrayList();
                    it = listA.iterator();
                    while (it.hasNext()) {
                        Iterator it4 = it;
                        srcVarR = ck7.r((i39) it.next());
                        if (srcVarR != null) {
                            arrayList.add(srcVarR);
                        }
                        it = it4;
                    }
                    arrayList2 = new ArrayList();
                    int i29 = i10;
                    size = arrayList.size();
                    mp4 mp4Var4 = mp4Var;
                    i13 = 0;
                    while (i13 < size) {
                        int i210 = size;
                        Object obj4 = arrayList.get(i13);
                        int i211 = i13 + 1;
                        srcVar = (src) obj4;
                        if (i8 != 0) {
                            str13 = str11;
                            if (!set7.contains(new Integer(srcVar.d()))) {
                            }
                            size = i210;
                            i13 = i211;
                            str11 = str13;
                        } else {
                            str13 = str11;
                        }
                        arrayList2.add(obj4);
                        size = i210;
                        i13 = i211;
                        str11 = str13;
                    }
                    String str111 = str11;
                    i10 = i29 + 1;
                    if (i8 != 0) {
                    }
                    jz8Var.v = null;
                    jz8Var.w = null;
                    jz8Var.x = null;
                    jz8Var.y = null;
                    jz8Var.z = null;
                    jz8Var.A = arrayList2;
                    jz8Var.B = strB;
                    jz8Var.C = i17;
                    jz8Var.D = i9;
                    jz8Var.E = i12;
                    jz8Var.F = i8;
                    jz8Var.G = i10;
                    jz8Var.J = 4;
                    if (pe8Var.F(i17, jz8Var, str3, strB) != jc3Var) {
                        int i212 = i12;
                        arrayList3 = arrayList2;
                        i14 = i212;
                        i15 = i17;
                        str12 = strB;
                    }
                }
                return jc3Var;
            }
            if (i19 == 3) {
                i10 = jz8Var.G;
                int i30 = jz8Var.F;
                i12 = jz8Var.E;
                i9 = jz8Var.D;
                int i31 = jz8Var.C;
                String str20 = jz8Var.z;
                String str21 = jz8Var.y;
                set7 = jz8Var.x;
                Set set9 = jz8Var.w;
                String str22 = jz8Var.v;
                d26.N(obj);
                i8 = i30;
                i17 = i31;
                str3 = str20;
                str11 = str21;
                str2 = str22;
                pbdVar = (pbd) obj;
                if (!pbdVar.a()) {
                    A(pbdVar, "ratings");
                    throw null;
                }
                c89Var = (c89) pbdVar.d;
                if (c89Var == null && (dy8VarB = c89Var.b()) != null && (strB = dy8VarB.b()) != null && (dy8VarB2 = c89Var.b()) != null) {
                    c89Var2 = c89Var;
                    if (!dy8VarB2.a()) {
                    }
                    if (c89Var2 != null) {
                        listA = c89Var2.a();
                    } else {
                        listA = null;
                    }
                    if (listA == null) {
                        listA = mp4Var;
                    }
                    arrayList = new ArrayList();
                    it = listA.iterator();
                    while (it.hasNext()) {
                        Iterator it5 = it;
                        srcVarR = ck7.r((i39) it.next());
                        if (srcVarR != null) {
                            arrayList.add(srcVarR);
                        }
                        it = it5;
                    }
                    arrayList2 = new ArrayList();
                    int i213 = i10;
                    size = arrayList.size();
                    mp4 mp4Var5 = mp4Var;
                    i13 = 0;
                    while (i13 < size) {
                        int i214 = size;
                        Object obj5 = arrayList.get(i13);
                        int i215 = i13 + 1;
                        srcVar = (src) obj5;
                        if (i8 != 0) {
                            str13 = str11;
                            if (!set7.contains(new Integer(srcVar.d()))) {
                            }
                            size = i214;
                            i13 = i215;
                            str11 = str13;
                        } else {
                            str13 = str11;
                        }
                        arrayList2.add(obj5);
                        size = i214;
                        i13 = i215;
                        str11 = str13;
                    }
                    String str112 = str11;
                    i10 = i213 + 1;
                    if (i8 != 0 || !arrayList2.isEmpty() || strB == null || i10 >= 5) {
                        jz8Var.v = null;
                        jz8Var.w = null;
                        jz8Var.x = null;
                        jz8Var.y = null;
                        jz8Var.z = null;
                        jz8Var.A = arrayList2;
                        jz8Var.B = strB;
                        jz8Var.C = i17;
                        jz8Var.D = i9;
                        jz8Var.E = i12;
                        jz8Var.F = i8;
                        jz8Var.G = i10;
                        jz8Var.J = 4;
                        if (pe8Var.F(i17, jz8Var, str3, strB) != jc3Var) {
                            int i216 = i12;
                            arrayList3 = arrayList2;
                            i14 = i216;
                            i15 = i17;
                            str12 = strB;
                        }
                    } else {
                        qz8Var = this;
                        strR0 = str112;
                        str8 = strB;
                        iU = i12;
                        set4 = set7;
                        mp4Var = mp4Var5;
                        jz8Var.v = str2;
                        jz8Var.w = null;
                        jz8Var.x = set4;
                        jz8Var.y = strR0;
                        jz8Var.z = str3;
                        jz8Var.A = null;
                        jz8Var.B = null;
                        jz8Var.C = i17;
                        jz8Var.D = i9;
                        jz8Var.E = iU;
                        jz8Var.F = i8;
                        jz8Var.G = i10;
                        jz8Var.J = 3;
                        bm2 bm2Var4 = qz8Var.b.a;
                        i11 = iU;
                        str9 = strR0;
                        str10 = str2;
                        jz8Var2 = jz8Var;
                        objE = bm2Var4.e(qo6.b, "users/{username}/ratings", new yn8(str10, str8, i11, str9, (byte) 0), new df7(bm2Var4, (byte) 22), jz8Var2);
                        if (objE != jc3Var) {
                            set7 = set4;
                            i12 = i11;
                            str11 = str9;
                            jz8Var = jz8Var2;
                            str2 = str10;
                            obj = objE;
                            pbdVar = (pbd) obj;
                            if (!pbdVar.a()) {
                                A(pbdVar, "ratings");
                                throw null;
                            }
                            c89Var = (c89) pbdVar.d;
                            if (c89Var == null) {
                                c89Var2 = c89Var;
                            } else {
                                c89Var2 = c89Var;
                            }
                        }
                    }
                    return jc3Var;
                }
                c89Var2 = c89Var;
                strB = null;
                if (c89Var2 != null) {
                    listA = c89Var2.a();
                } else {
                    listA = null;
                }
                if (listA == null) {
                    listA = mp4Var;
                }
                arrayList = new ArrayList();
                it = listA.iterator();
                while (it.hasNext()) {
                    Iterator it6 = it;
                    srcVarR = ck7.r((i39) it.next());
                    if (srcVarR != null) {
                        arrayList.add(srcVarR);
                    }
                    it = it6;
                }
                arrayList2 = new ArrayList();
                int i217 = i10;
                size = arrayList.size();
                mp4 mp4Var6 = mp4Var;
                i13 = 0;
                while (i13 < size) {
                    int i218 = size;
                    Object obj6 = arrayList.get(i13);
                    int i219 = i13 + 1;
                    srcVar = (src) obj6;
                    if (i8 != 0) {
                        str13 = str11;
                        if (!set7.contains(new Integer(srcVar.d()))) {
                        }
                        size = i218;
                        i13 = i219;
                        str11 = str13;
                    } else {
                        str13 = str11;
                    }
                    arrayList2.add(obj6);
                    size = i218;
                    i13 = i219;
                    str11 = str13;
                }
                String str113 = str11;
                i10 = i217 + 1;
                if (i8 != 0) {
                }
                jz8Var.v = null;
                jz8Var.w = null;
                jz8Var.x = null;
                jz8Var.y = null;
                jz8Var.z = null;
                jz8Var.A = arrayList2;
                jz8Var.B = strB;
                jz8Var.C = i17;
                jz8Var.D = i9;
                jz8Var.E = i12;
                jz8Var.F = i8;
                jz8Var.G = i10;
                jz8Var.J = 4;
                if (pe8Var.F(i17, jz8Var, str3, strB) != jc3Var) {
                    int i2110 = i12;
                    arrayList3 = arrayList2;
                    i14 = i2110;
                    i15 = i17;
                    str12 = strB;
                }
                return jc3Var;
            }
            if (i19 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i14 = jz8Var.E;
            i15 = jz8Var.C;
            str12 = jz8Var.B;
            arrayList3 = jz8Var.A;
            Set set10 = jz8Var.x;
            Set set11 = jz8Var.w;
            d26.N(obj);
        }
        if (str12 != null) {
            i16 = i15 + 1;
        } else {
            i16 = i15;
        }
        return new z2b(arrayList3, new b3b(i15, i14, i16, arrayList3.size() + ((i15 - 1) * i14)));
        pbd pbdVar2 = (pbd) obj;
        if (pbdVar2.a() && (t79Var = (t79) pbdVar2.d) != null && x(t79Var)) {
            return new z2b(mp4Var, new b3b(i17, i3, 1, 0));
        }
        iU = zsk.u(i3, 1, 100);
        strR0 = ql2.R0(set3, ",", null, null, new or4(qz8Var, (byte) 29), 30);
        str3 = str2 + "|" + strR0 + "|" + iU;
        if (i17 <= 1) {
            str7 = null;
            if (i17 <= 1) {
            }
            set6 = set4;
            if (set6 != null) {
                i7 = 1;
            } else {
                i7 = 1;
            }
            i8 = i7 ^ 1;
            str8 = str7;
            i9 = i3;
            i10 = 0;
            jz8Var.v = str2;
            jz8Var.w = null;
            jz8Var.x = set4;
            jz8Var.y = strR0;
            jz8Var.z = str3;
            jz8Var.A = null;
            jz8Var.B = null;
            jz8Var.C = i17;
            jz8Var.D = i9;
            jz8Var.E = iU;
            jz8Var.F = i8;
            jz8Var.G = i10;
            jz8Var.J = 3;
            bm2 bm2Var5 = qz8Var.b.a;
            i11 = iU;
            str9 = strR0;
            str10 = str2;
            jz8Var2 = jz8Var;
            objE = bm2Var5.e(qo6.b, "users/{username}/ratings", new yn8(str10, str8, i11, str9, (byte) 0), new df7(bm2Var5, (byte) 22), jz8Var2);
            if (objE != jc3Var) {
                set7 = set4;
                i12 = i11;
                str11 = str9;
                jz8Var = jz8Var2;
                str2 = str10;
                obj = objE;
                pbdVar = (pbd) obj;
                if (!pbdVar.a()) {
                    A(pbdVar, "ratings");
                    throw null;
                }
                c89Var = (c89) pbdVar.d;
                if (c89Var == null) {
                    c89Var2 = c89Var;
                } else {
                    c89Var2 = c89Var;
                }
                strB = null;
                if (c89Var2 != null) {
                    listA = c89Var2.a();
                } else {
                    listA = null;
                }
                if (listA == null) {
                    listA = mp4Var;
                }
                arrayList = new ArrayList();
                it = listA.iterator();
                while (it.hasNext()) {
                    Iterator it7 = it;
                    srcVarR = ck7.r((i39) it.next());
                    if (srcVarR != null) {
                        arrayList.add(srcVarR);
                    }
                    it = it7;
                }
                arrayList2 = new ArrayList();
                int i2111 = i10;
                size = arrayList.size();
                mp4 mp4Var7 = mp4Var;
                i13 = 0;
                while (i13 < size) {
                    int i2112 = size;
                    Object obj7 = arrayList.get(i13);
                    int i2113 = i13 + 1;
                    srcVar = (src) obj7;
                    if (i8 != 0) {
                        str13 = str11;
                        if (!set7.contains(new Integer(srcVar.d()))) {
                        }
                        size = i2112;
                        i13 = i2113;
                        str11 = str13;
                    } else {
                        str13 = str11;
                    }
                    arrayList2.add(obj7);
                    size = i2112;
                    i13 = i2113;
                    str11 = str13;
                }
                String str114 = str11;
                i10 = i2111 + 1;
                if (i8 != 0) {
                }
                jz8Var.v = null;
                jz8Var.w = null;
                jz8Var.x = null;
                jz8Var.y = null;
                jz8Var.z = null;
                jz8Var.A = arrayList2;
                jz8Var.B = strB;
                jz8Var.C = i17;
                jz8Var.D = i9;
                jz8Var.E = i12;
                jz8Var.F = i8;
                jz8Var.G = i10;
                jz8Var.J = 4;
                if (pe8Var.F(i17, jz8Var, str3, strB) != jc3Var) {
                    int i2114 = i12;
                    arrayList3 = arrayList2;
                    i14 = i2114;
                    i15 = i17;
                    str12 = strB;
                    if (str12 != null) {
                        i16 = i15 + 1;
                    } else {
                        i16 = i15;
                    }
                    return new z2b(arrayList3, new b3b(i15, i14, i16, arrayList3.size() + ((i15 - 1) * i14)));
                }
            }
        } else {
            jz8Var.v = str2;
            jz8Var.w = null;
            jz8Var.x = set4;
            jz8Var.y = strR0;
            jz8Var.z = str3;
            jz8Var.C = i17;
            jz8Var.D = i3;
            jz8Var.E = iU;
            jz8Var.J = 2;
            objI = pe8Var.i(i17, jz8Var, str3);
            if (objI != jc3Var) {
                int i220 = i17;
                i4 = i3;
                i5 = iU;
                obj = objI;
                set5 = set4;
                i6 = i220;
                String str115 = str2;
                str4 = strR0;
                str5 = str3;
                str6 = str115;
                String str116 = (String) obj;
                iU = i5;
                i3 = i4;
                i17 = i6;
                set4 = set5;
                str7 = str116;
                String str117 = str6;
                str3 = str5;
                strR0 = str4;
                str2 = str117;
                if (i17 <= 1) {
                }
                set6 = set4;
                if (set6 != null) {
                    i7 = 1;
                } else {
                    i7 = 1;
                }
                i8 = i7 ^ 1;
                str8 = str7;
                i9 = i3;
                i10 = 0;
                jz8Var.v = str2;
                jz8Var.w = null;
                jz8Var.x = set4;
                jz8Var.y = strR0;
                jz8Var.z = str3;
                jz8Var.A = null;
                jz8Var.B = null;
                jz8Var.C = i17;
                jz8Var.D = i9;
                jz8Var.E = iU;
                jz8Var.F = i8;
                jz8Var.G = i10;
                jz8Var.J = 3;
                bm2 bm2Var6 = qz8Var.b.a;
                i11 = iU;
                str9 = strR0;
                str10 = str2;
                jz8Var2 = jz8Var;
                objE = bm2Var6.e(qo6.b, "users/{username}/ratings", new yn8(str10, str8, i11, str9, (byte) 0), new df7(bm2Var6, (byte) 22), jz8Var2);
                if (objE != jc3Var) {
                    set7 = set4;
                    i12 = i11;
                    str11 = str9;
                    jz8Var = jz8Var2;
                    str2 = str10;
                    obj = objE;
                    pbdVar = (pbd) obj;
                    if (!pbdVar.a()) {
                        A(pbdVar, "ratings");
                        throw null;
                    }
                    c89Var = (c89) pbdVar.d;
                    if (c89Var == null) {
                        c89Var2 = c89Var;
                    } else {
                        c89Var2 = c89Var;
                    }
                    strB = null;
                    if (c89Var2 != null) {
                        listA = c89Var2.a();
                    } else {
                        listA = null;
                    }
                    if (listA == null) {
                        listA = mp4Var;
                    }
                    arrayList = new ArrayList();
                    it = listA.iterator();
                    while (it.hasNext()) {
                        Iterator it8 = it;
                        srcVarR = ck7.r((i39) it.next());
                        if (srcVarR != null) {
                            arrayList.add(srcVarR);
                        }
                        it = it8;
                    }
                    arrayList2 = new ArrayList();
                    int i2115 = i10;
                    size = arrayList.size();
                    mp4 mp4Var8 = mp4Var;
                    i13 = 0;
                    while (i13 < size) {
                        int i2116 = size;
                        Object obj8 = arrayList.get(i13);
                        int i2117 = i13 + 1;
                        srcVar = (src) obj8;
                        if (i8 != 0) {
                            str13 = str11;
                            if (!set7.contains(new Integer(srcVar.d()))) {
                            }
                            size = i2116;
                            i13 = i2117;
                            str11 = str13;
                        } else {
                            str13 = str11;
                        }
                        arrayList2.add(obj8);
                        size = i2116;
                        i13 = i2117;
                        str11 = str13;
                    }
                    String str118 = str11;
                    i10 = i2115 + 1;
                    if (i8 != 0) {
                    }
                    jz8Var.v = null;
                    jz8Var.w = null;
                    jz8Var.x = null;
                    jz8Var.y = null;
                    jz8Var.z = null;
                    jz8Var.A = arrayList2;
                    jz8Var.B = strB;
                    jz8Var.C = i17;
                    jz8Var.D = i9;
                    jz8Var.E = i12;
                    jz8Var.F = i8;
                    jz8Var.G = i10;
                    jz8Var.J = 4;
                    if (pe8Var.F(i17, jz8Var, str3, strB) != jc3Var) {
                        int i2118 = i12;
                        arrayList3 = arrayList2;
                        i14 = i2118;
                        i15 = i17;
                        str12 = strB;
                        if (str12 != null) {
                            i16 = i15 + 1;
                        } else {
                            i16 = i15;
                        }
                        return new z2b(arrayList3, new b3b(i15, i14, i16, arrayList3.size() + ((i15 - 1) * i14)));
                    }
                }
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:51:0x0101 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object y(long j, la3 la3Var) {
        nz8 nz8Var;
        long j2;
        long j3;
        t4a t4aVar;
        long j4;
        long j5;
        List list;
        v4a v4aVar;
        long j6;
        List list2;
        if (la3Var instanceof nz8) {
            nz8Var = (nz8) la3Var;
            int i = nz8Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                nz8Var.B = i - Integer.MIN_VALUE;
            } else {
                nz8Var = new nz8(this, la3Var);
            }
        } else {
            nz8Var = new nz8(this, la3Var);
        }
        nz8 nz8Var2 = nz8Var;
        Object objW = nz8Var2.z;
        int i2 = nz8Var2.B;
        List list3 = mp4.q;
        HashMap map = this.i;
        v4a v4aVar2 = this.h;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        try {
            try {
                try {
                    if (i2 == 0) {
                        d26.N(objW);
                        gu3 gu3Var = gu3.a;
                        long jA = gu3.A();
                        nz8Var2.x = v4aVar2;
                        nz8Var2.v = j;
                        nz8Var2.w = jA;
                        nz8Var2.B = 1;
                        if (v4aVar2.c(nz8Var2) != jc3Var) {
                            j2 = j;
                            j3 = jA;
                            t4aVar = v4aVar2;
                        }
                        return jc3Var;
                    }
                    if (i2 == 1) {
                        long j7 = nz8Var2.w;
                        long j8 = nz8Var2.v;
                        t4a t4aVar2 = (t4a) nz8Var2.x;
                        d26.N(objW);
                        t4aVar = t4aVar2;
                        j2 = j8;
                        j3 = j7;
                    } else {
                        if (i2 == 2) {
                            j5 = nz8Var2.w;
                            j4 = nz8Var2.v;
                            try {
                                d26.N(objW);
                                list2 = (List) objW;
                                if (list2 != null) {
                                    list3 = list2;
                                }
                            } catch (Exception unused) {
                            }
                            if (!list3.isEmpty()) {
                                return list3;
                            }
                            nz8Var2.x = list3;
                            nz8Var2.y = v4aVar2;
                            nz8Var2.v = j4;
                            nz8Var2.w = j5;
                            nz8Var2.B = 3;
                            if (v4aVar2.c(nz8Var2) != jc3Var) {
                                list = list3;
                                v4aVar = v4aVar2;
                                j6 = j4;
                            }
                            return jc3Var;
                        }
                        if (i2 != 3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j5 = nz8Var2.w;
                        j6 = nz8Var2.v;
                        v4aVar = nz8Var2.y;
                        list = (List) nz8Var2.x;
                        d26.N(objW);
                    }
                    try {
                        map.put(new Long(j6), new dz8(j5, list));
                        return list;
                    } finally {
                        v4aVar.g(null);
                    }
                    jz jzVar = new jz((byte) 2, j2, ja3Var, this);
                    nz8Var2.x = null;
                    nz8Var2.v = j2;
                    nz8Var2.w = j3;
                    nz8Var2.B = 2;
                    objW = bv3.W(5000L, jzVar, nz8Var2);
                    if (objW != jc3Var) {
                        long j9 = j3;
                        j4 = j2;
                        j5 = j9;
                        list2 = (List) objW;
                        if (list2 != null) {
                            list3 = list2;
                        }
                        if (!list3.isEmpty()) {
                            return list3;
                        }
                        nz8Var2.x = list3;
                        nz8Var2.y = v4aVar2;
                        nz8Var2.v = j4;
                        nz8Var2.w = j5;
                        nz8Var2.B = 3;
                        if (v4aVar2.c(nz8Var2) != jc3Var) {
                            list = list3;
                            v4aVar = v4aVar2;
                            j6 = j4;
                            map.put(new Long(j6), new dz8(j5, list));
                            return list;
                        }
                    }
                } catch (Exception unused2) {
                    long j10 = j3;
                    j4 = j2;
                    j5 = j10;
                }
                dz8 dz8Var = (dz8) map.get(new Long(j2));
                t4aVar.g(null);
                if (dz8Var != null) {
                    if (j3 - dz8Var.a() >= 21600000) {
                        dz8Var = null;
                    }
                    if (dz8Var != null) {
                        return dz8Var.b();
                    }
                }
                return jc3Var;
            } catch (Throwable th) {
                t4aVar.g(null);
                throw th;
            }
        } catch (CancellationException e) {
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(String str, la3 la3Var) throws Throwable {
        pz8 pz8Var;
        if (la3Var instanceof pz8) {
            pz8Var = (pz8) la3Var;
            int i = pz8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                pz8Var.x = i - Integer.MIN_VALUE;
            } else {
                pz8Var = new pz8(this, la3Var);
            }
        } else {
            pz8Var = new pz8(this, la3Var);
        }
        Object objV = pz8Var.v;
        int i2 = pz8Var.x;
        if (i2 == 0) {
            d26.N(objV);
            pz8Var.x = 1;
            objV = v(str, pz8Var);
            Object obj = jc3.q;
            if (objV == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        pbd pbdVar = (pbd) objV;
        if (!pbdVar.a()) {
            A(pbdVar, "profile");
            throw null;
        }
        t79 t79Var = (t79) pbdVar.d;
        if (t79Var == null || !x(t79Var)) {
            return woi.a;
        }
        throw new dyb();
    }
}
