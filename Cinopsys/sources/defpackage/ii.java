package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.cinopsys.movieshows.MainActivity;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class ii extends ojg implements ut5 {
    public Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public byte x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ii(Object obj, Object obj2, Object obj3, Object obj4, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0088 A[Catch: all -> 0x00bb, TryCatch #0 {all -> 0x00bb, blocks: (B:8:0x0022, B:13:0x0035, B:27:0x007c, B:29:0x0088, B:37:0x00a3, B:16:0x003d, B:22:0x005b, B:24:0x005f, B:19:0x0044), top: B:53:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:32:0x009a  */
    /* JADX WARN: Code duplicated, block: B:34:0x009d  */
    /* JADX WARN: Code duplicated, block: B:35:0x009f  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b6, code lost:
    
        if (defpackage.i53.T(r14, r6, r13) == r8) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object A(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.A(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (r7 != r4) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if (r7 != r4) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
    
        if (r7 != r4) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
    
        if (r7 != r4) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        if (r7 != r4) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a3, code lost:
    
        if (r7 != r4) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b1, code lost:
    
        if (r7 != r4) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c0, code lost:
    
        if (r7 != r4) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cf, code lost:
    
        if (r7 == r4) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d1, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.B(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0085 A[PHI: r0 r1
      0x0085: PHI (r0v7 sp9) = (r0v6 sp9), (r0v11 sp9) binds: [B:19:0x0083, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r1v8 java.lang.Object) = (r1v7 java.lang.Object), (r1v10 java.lang.Object) binds: [B:19:0x0083, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x009b  */
    private final Object C(Object obj) {
        sp9 sp9VarZ;
        Object objV;
        Object objV2;
        Object obj2;
        Object obj3;
        pfi pfiVar = (pfi) this.A;
        byte b = this.x;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            this.A = pfiVar;
            this.x = (byte) 1;
            if (ayc.x(pfiVar, "DROP TABLE IF EXISTS temp.mirror_changed", this) != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            d26.N(obj);
        } else {
            if (b == 2) {
                d26.N(obj);
                sp9VarZ = ((vp9) this.B).a.z();
                md9 md9Var = new md9((byte) 12);
                this.A = null;
                this.y = sp9VarZ;
                this.x = (byte) 3;
                objV = V(sp9VarZ, md9Var, this);
                if (objV != jc3Var) {
                    md9 md9Var2 = new md9((byte) 13);
                    this.A = null;
                    this.y = null;
                    this.z = objV;
                    this.x = (byte) 4;
                    objV2 = V(sp9VarZ, md9Var2, this);
                    if (objV2 != jc3Var) {
                        obj2 = objV2;
                        obj3 = objV;
                    }
                }
                return jc3Var;
            }
            if (b == 3) {
                sp9VarZ = (sp9) this.y;
                d26.N(obj);
                objV = obj;
                md9 md9Var3 = new md9((byte) 13);
                this.A = null;
                this.y = null;
                this.z = objV;
                this.x = (byte) 4;
                objV2 = V(sp9VarZ, md9Var3, this);
                if (objV2 != jc3Var) {
                    obj2 = objV2;
                    obj3 = objV;
                }
                return jc3Var;
            }
            if (b != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj3 = this.z;
            d26.N(obj);
            obj2 = obj;
        }
        return new k3b(obj3, obj2);
        String strConcat = "CREATE TEMP TABLE mirror_changed AS ".concat(ql2.R0(vp9.b, " UNION ", null, null, new md9((byte) 11), 30));
        this.A = null;
        this.x = (byte) 2;
        if (ayc.x(pfiVar, strConcat, this) != jc3Var) {
            sp9VarZ = ((vp9) this.B).a.z();
            md9 md9Var4 = new md9((byte) 12);
            this.A = null;
            this.y = sp9VarZ;
            this.x = (byte) 3;
            objV = V(sp9VarZ, md9Var4, this);
            if (objV != jc3Var) {
                md9 md9Var5 = new md9((byte) 13);
                this.A = null;
                this.y = null;
                this.z = objV;
                this.x = (byte) 4;
                objV2 = V(sp9VarZ, md9Var5, this);
                if (objV2 != jc3Var) {
                    obj2 = objV2;
                    obj3 = objV;
                    return new k3b(obj3, obj2);
                }
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0097, code lost:
    
        if (r9.b(r2) == r0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object E(java.lang.Object r25) {
        /*
            r24 = this;
            r0 = r24
            java.lang.Object r1 = r0.y
            l0a r1 = (defpackage.l0a) r1
            fy6 r2 = r1.v
            java.lang.Object r3 = r0.A
            nv9 r3 = (defpackage.nv9) r3
            byte r4 = r0.x
            r5 = 0
            r6 = 2
            r7 = 1
            jc3 r8 = defpackage.jc3.q
            if (r4 == 0) goto L2f
            if (r4 == r7) goto L25
            if (r4 != r6) goto L1f
            defpackage.d26.N(r25)
            r9 = r2
            goto L9a
        L1f:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r5
        L25:
            defpackage.d26.N(r25)
            r1 = r25
            r22 = r2
            r2 = r0
            r0 = r8
            goto L85
        L2f:
            defpackage.d26.N(r25)
            w6j r4 = r1.k
            r9 = r2
            java.lang.String r2 = r1.z
            java.lang.Object r10 = r0.z
            java.lang.String r10 = (java.lang.String) r10
            r11 = r5
            r5 = r10
            java.lang.String r10 = r3.b
            java.lang.String r12 = r3.t
            if (r12 == 0) goto L45
            r11 = r12
            goto L4e
        L45:
            boolean r12 = r1.D
            if (r12 != 0) goto L4d
            boolean r1 = r1.B
            if (r1 != 0) goto L4e
        L4d:
            r11 = r10
        L4e:
            java.lang.Integer r12 = r3.c
            java.lang.Integer r13 = defpackage.gk7.B(r3)
            java.lang.String r14 = defpackage.gk7.s(r3)
            java.lang.Double r1 = r3.g
            java.lang.Boolean r17 = java.lang.Boolean.TRUE
            r0.x = r7
            r3 = 1
            r16 = r1
            r1 = r4
            r4 = 1
            r6 = 0
            r7 = 0
            r18 = r8
            r8 = 0
            r19 = r9
            r9 = 0
            r15 = 0
            r21 = r18
            r18 = 0
            r22 = r19
            r19 = 0
            r23 = r21
            r21 = 1974512(0x1e20f0, float:2.76688E-39)
            r20 = r0
            r0 = r23
            java.lang.Object r1 = defpackage.w6j.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r2 = r20
            if (r1 == r0) goto L99
        L85:
            tk8 r1 = (defpackage.tk8) r1
            java.lang.Object r3 = r2.B
            gt5 r3 = (defpackage.gt5) r3
            r3.j(r1)
            r15 = 2
            r2.x = r15
            r9 = r22
            java.lang.Object r1 = r9.b(r2)
            if (r1 != r0) goto L9a
        L99:
            return r0
        L9a:
            ced r0 = defpackage.ced.q
            r9.a(r0)
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.E(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0198  */
    /* JADX WARN: Code duplicated, block: B:54:0x0259 A[LOOP:1: B:54:0x0259->B:68:?, LOOP_START] */
    private final Object F(Object obj) {
        n5g n5gVar;
        Object acdVar;
        Object value;
        Object value2;
        ii iiVar = this;
        l0a l0aVar = (l0a) iiVar.z;
        n5g n5gVar2 = l0aVar.K;
        byte b = iiVar.x;
        woi woiVar = woi.a;
        try {
            if (b == 0) {
                d26.N(obj);
                while (true) {
                    Object value3 = n5gVar2.getValue();
                    if (n5gVar2.i(value3, nz9.a((nz9) value3, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, true, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -4194305, 4194303))) {
                        break;
                    }
                    iiVar = this;
                }
                String str = (String) iiVar.A;
                nv9 nv9Var = (nv9) iiVar.B;
                boolean z = l0aVar.B;
                kfa kfaVar = l0aVar.n;
                jc3 jc3Var = jc3.q;
                if (z) {
                    String str2 = l0aVar.z;
                    String strT = l0aVar.T(nv9Var);
                    Integer num = nv9Var.c;
                    Integer numB = gk7.B(nv9Var);
                    String strS = gk7.s(nv9Var);
                    String strA = gk7.A(nv9Var);
                    Integer num2 = nv9Var.i;
                    Double d = nv9Var.g;
                    ea8 ea8Var = nv9Var.j;
                    String string = ea8Var != null ? ea8Var.toString() : null;
                    String str3 = nv9Var.e;
                    iiVar.y = null;
                    iiVar.x = (byte) 1;
                    if (kfaVar.C(str2, str, strT, (32768 & 8) != 0 ? null : num, (32768 & 16) != 0 ? null : numB, (32768 & 32) != 0 ? null : strS, (32768 & 64) != 0 ? null : null, (32768 & 128) != 0 ? null : strA, (32768 & 256) != 0 ? null : num2, (32768 & 512) != 0 ? null : d, (32768 & 1024) != 0 ? null : string, (32768 & 2048) != 0 ? false : true, (32768 & 4096) != 0 ? null : null, (32768 & 8192) != 0 ? null : null, (32768 & 16384) != 0 ? null : str3, (32768 & 32768) != 0, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    try {
                        String str4 = l0aVar.z;
                        String strT2 = l0aVar.T(nv9Var);
                        Integer num3 = nv9Var.c;
                        Integer numB2 = gk7.B(nv9Var);
                        String strS2 = gk7.s(nv9Var);
                        try {
                            String strA2 = gk7.A(nv9Var);
                            Integer num4 = nv9Var.i;
                            Double d2 = nv9Var.g;
                            ea8 ea8Var2 = nv9Var.j;
                            String string2 = ea8Var2 != null ? ea8Var2.toString() : null;
                            String str5 = nv9Var.e;
                            iiVar.y = null;
                            iiVar.x = (byte) 2;
                            n5gVar = n5gVar2;
                            try {
                                if (kfaVar.y(str4, str, strT2, (2048 & 8) != 0 ? null : num3, (2048 & 16) != 0 ? null : numB2, (2048 & 32) != 0 ? null : strS2, (2048 & 64) != 0 ? null : strA2, (2048 & 128) != 0 ? null : num4, (2048 & 256) != 0 ? null : d2, (2048 & 512) != 0 ? null : string2, (2048 & 1024) != 0 ? null : str5, (2048 & 2048) != 0, iiVar) == jc3Var) {
                                    return jc3Var;
                                }
                            } catch (Throwable th) {
                                th = th;
                                acdVar = new acd(th);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            n5gVar = n5gVar2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        n5gVar = n5gVar2;
                    }
                }
                acdVar = woiVar;
                if (!(acdVar instanceof acd)) {
                    do {
                        value2 = n5gVar.getValue();
                    } while (!n5gVar.i(value2, nz9.a((nz9) value2, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -6291457, 4194303)));
                }
                if (dcd.a(acdVar) != null) {
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -4194305, 4194303)));
                }
                return woiVar;
            }
            if (b != 1 && b != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            n5gVar = n5gVar2;
            acdVar = woiVar;
        } catch (Throwable th4) {
            th = th4;
            n5gVar = n5gVar2;
        }
        if (!(acdVar instanceof acd)) {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, nz9.a((nz9) value2, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -6291457, 4194303)));
        }
        if (dcd.a(acdVar) != null) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -4194305, 4194303)));
        }
        return woiVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a6, code lost:
    
        if (r1.B(r1, r2, r1, true, r22) != r14) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012b, code lost:
    
        if (r0 == r14) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v2, types: [ega] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19, types: [kfa] */
    /* JADX WARN: Type inference failed for: r1v21, types: [kfa] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v9, types: [kfa] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object G(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.G(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        if (r8.m(defpackage.mm4.a, r7) == r5) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object H(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.z
            qza r0 = (defpackage.qza) r0
            byte r1 = r7.x
            r2 = 3
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L2d
            if (r1 == r4) goto L24
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L17
            defpackage.d26.N(r8)
            goto L72
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L1e:
            java.lang.Object r1 = r7.y
            defpackage.d26.N(r8)
            goto L5d
        L24:
            defpackage.d26.N(r8)
            dcd r8 = (defpackage.dcd) r8
            java.lang.Object r8 = r8.q
        L2b:
            r1 = r8
            goto L3f
        L2d:
            defpackage.d26.N(r8)
            d98 r8 = r0.x
            java.lang.Object r1 = r7.A
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r7.x = r4
            java.lang.Object r8 = r8.h(r1, r7)
            if (r8 != r5) goto L2b
            goto L71
        L3f:
            java.lang.Object r8 = r7.B
            bu0 r8 = (defpackage.bu0) r8
            boolean r4 = r1 instanceof defpackage.acd
            if (r4 != 0) goto L5d
            r4 = r1
            java.lang.String r4 = (java.lang.String) r4
            vxa r6 = new vxa
            java.lang.String r8 = r8.b()
            r6.<init>(r4, r8)
            r7.y = r1
            r7.x = r3
            java.lang.Object r8 = r0.m(r6, r7)
            if (r8 == r5) goto L71
        L5d:
            java.lang.Throwable r8 = defpackage.dcd.a(r1)
            if (r8 == 0) goto L72
            roe r8 = r0.O
            r7.y = r1
            r7.x = r2
            mm4 r0 = defpackage.mm4.a
            java.lang.Object r7 = r8.m(r0, r7)
            if (r7 != r5) goto L72
        L71:
            return r5
        L72:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.H(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
    
        if (r0.g(r1, r9, r8) == r5) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object I(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.A
            qza r0 = (defpackage.qza) r0
            byte r1 = r8.x
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L15
            defpackage.d26.N(r9)
            goto L5c
        L15:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r4
        L1b:
            java.lang.Object r0 = r8.z
            uxa r0 = (defpackage.uxa) r0
            java.lang.Object r1 = r8.y
            qza r1 = (defpackage.qza) r1
            defpackage.d26.N(r9)
            r7 = r1
            r1 = r0
            r0 = r7
            goto L4b
        L2a:
            defpackage.d26.N(r9)
            uxa r9 = new uxa
            java.lang.Object r1 = r8.B
            qub r1 = (defpackage.qub) r1
            eub r6 = defpackage.eub.q
            r9.<init>(r6, r4, r1)
            ixb r1 = r0.c
            rg5 r1 = r1.o
            r8.y = r0
            r8.z = r9
            r8.x = r3
            java.lang.Object r1 = defpackage.bf3.v(r1, r8)
            if (r1 == r5) goto L5b
            r7 = r1
            r1 = r9
            r9 = r7
        L4b:
            java.util.List r9 = defpackage.bn1.N(r9)
            r8.y = r4
            r8.z = r4
            r8.x = r2
            java.lang.Object r8 = r0.g(r1, r9, r8)
            if (r8 != r5) goto L5c
        L5b:
            return r5
        L5c:
            woi r8 = defpackage.woi.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.I(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        if (r7.g(r0, r6) == r5) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object J(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.y
            qza r0 = (defpackage.qza) r0
            byte r1 = r6.x
            r2 = 3
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L26
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L17
            defpackage.d26.N(r7)
            goto L54
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            r6 = 0
            return r6
        L1e:
            defpackage.d26.N(r7)
            goto L45
        L22:
            defpackage.d26.N(r7)
            goto L37
        L26:
            defpackage.d26.N(r7)
            vc8 r7 = r0.w
            java.lang.Object r1 = r6.z
            java.lang.String r1 = (java.lang.String) r1
            r6.x = r4
            java.lang.Object r7 = r7.h(r1, r6)
            if (r7 == r5) goto L53
        L37:
            vc8 r7 = r0.w
            java.lang.Object r1 = r6.A
            java.lang.String r1 = (java.lang.String) r1
            r6.x = r3
            java.lang.Object r7 = r7.i(r1, r6)
            if (r7 == r5) goto L53
        L45:
            vc8 r7 = r0.w
            java.lang.Object r0 = r6.B
            java.lang.String r0 = (java.lang.String) r0
            r6.x = r2
            java.lang.Object r6 = r7.g(r0, r6)
            if (r6 != r5) goto L54
        L53:
            return r5
        L54:
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.J(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a6, code lost:
    
        if (r1.B(r1, r2, r1, true, r108) != r14) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0124, code lost:
    
        if (r0 == r14) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v2, types: [qza] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v18, types: [kfa] */
    /* JADX WARN: Type inference failed for: r1v20, types: [kfa] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v8, types: [kfa] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object K(java.lang.Object r109) {
        /*
            Method dump skipped, instruction units count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.K(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00f9 A[Catch: Exception -> 0x01a4, TryCatch #2 {Exception -> 0x01a4, blocks: (B:29:0x00f3, B:31:0x00f9, B:33:0x0105, B:34:0x0108, B:35:0x012c, B:37:0x0132, B:39:0x013e, B:40:0x0141, B:41:0x0169, B:43:0x016f, B:45:0x0177, B:46:0x017a, B:47:0x0197, B:11:0x0028, B:18:0x0075, B:20:0x007a, B:23:0x00ae, B:16:0x0063), top: B:62:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0105 A[Catch: Exception -> 0x01a4, TryCatch #2 {Exception -> 0x01a4, blocks: (B:29:0x00f3, B:31:0x00f9, B:33:0x0105, B:34:0x0108, B:35:0x012c, B:37:0x0132, B:39:0x013e, B:40:0x0141, B:41:0x0169, B:43:0x016f, B:45:0x0177, B:46:0x017a, B:47:0x0197, B:11:0x0028, B:18:0x0075, B:20:0x007a, B:23:0x00ae, B:16:0x0063), top: B:62:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0132 A[Catch: Exception -> 0x01a4, TryCatch #2 {Exception -> 0x01a4, blocks: (B:29:0x00f3, B:31:0x00f9, B:33:0x0105, B:34:0x0108, B:35:0x012c, B:37:0x0132, B:39:0x013e, B:40:0x0141, B:41:0x0169, B:43:0x016f, B:45:0x0177, B:46:0x017a, B:47:0x0197, B:11:0x0028, B:18:0x0075, B:20:0x007a, B:23:0x00ae, B:16:0x0063), top: B:62:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x013e A[Catch: Exception -> 0x01a4, TryCatch #2 {Exception -> 0x01a4, blocks: (B:29:0x00f3, B:31:0x00f9, B:33:0x0105, B:34:0x0108, B:35:0x012c, B:37:0x0132, B:39:0x013e, B:40:0x0141, B:41:0x0169, B:43:0x016f, B:45:0x0177, B:46:0x017a, B:47:0x0197, B:11:0x0028, B:18:0x0075, B:20:0x007a, B:23:0x00ae, B:16:0x0063), top: B:62:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x016f A[Catch: Exception -> 0x01a4, TryCatch #2 {Exception -> 0x01a4, blocks: (B:29:0x00f3, B:31:0x00f9, B:33:0x0105, B:34:0x0108, B:35:0x012c, B:37:0x0132, B:39:0x013e, B:40:0x0141, B:41:0x0169, B:43:0x016f, B:45:0x0177, B:46:0x017a, B:47:0x0197, B:11:0x0028, B:18:0x0075, B:20:0x007a, B:23:0x00ae, B:16:0x0063), top: B:62:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0177 A[Catch: Exception -> 0x01a4, TryCatch #2 {Exception -> 0x01a4, blocks: (B:29:0x00f3, B:31:0x00f9, B:33:0x0105, B:34:0x0108, B:35:0x012c, B:37:0x0132, B:39:0x013e, B:40:0x0141, B:41:0x0169, B:43:0x016f, B:45:0x0177, B:46:0x017a, B:47:0x0197, B:11:0x0028, B:18:0x0075, B:20:0x007a, B:23:0x00ae, B:16:0x0063), top: B:62:0x0013 }] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ef, code lost:
    
        if (r4.a(r9, r29) == r8) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object L(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.L(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (r2.d(r22, r2, r3, r4, r0) == r6) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
    
        if (r0 == r6) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object M(java.lang.Object r23) {
        /*
            r22 = this;
            r1 = r22
            java.lang.Object r0 = r1.B
            teb r0 = (defpackage.teb) r0
            java.lang.Object r2 = r1.z
            igb r2 = (defpackage.igb) r2
            byte r3 = r1.x
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L25
            if (r3 == r5) goto L21
            if (r3 != r4) goto L1a
            defpackage.d26.N(r23)
            r0 = r23
            goto L59
        L1a:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            r0 = 0
            return r0
        L21:
            defpackage.d26.N(r23)
            goto L92
        L25:
            defpackage.d26.N(r23)
            java.lang.Object r3 = r1.y
            bgb r3 = (defpackage.bgb) r3
            boolean r3 = r3.q
            jc3 r6 = defpackage.jc3.q
            if (r3 != 0) goto L4c
            k65 r2 = r2.e
            java.lang.Object r3 = r1.A
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = r0.b
            r7 = r2
            java.lang.Integer r2 = defpackage.dbb.O(r0)
            java.lang.String r0 = r0.k
            r1.x = r5
            r5 = r0
            r0 = r7
            java.lang.Object r0 = r0.d(r1, r2, r3, r4, r5)
            if (r0 != r6) goto L92
            goto L58
        L4c:
            zsg r0 = r2.f
            xrb r0 = r0.b
            r1.x = r4
            java.lang.Object r0 = defpackage.bf3.v(r0, r1)
            if (r0 != r6) goto L59
        L58:
            return r6
        L59:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L8f
            n5g r0 = r2.m
        L63:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            bgb r2 = (defpackage.bgb) r2
            r20 = 0
            r21 = 393215(0x5ffff, float:5.51012E-40)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 1
            bgb r2 = defpackage.bgb.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            boolean r1 = r0.i(r1, r2)
            if (r1 == 0) goto L63
            goto L92
        L8f:
            r2.k()
        L92:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.M(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
    
        if (r7 == r5) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object N(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.z
            qnc r0 = (defpackage.qnc) r0
            java.lang.Object r1 = r6.B
            e4a r1 = (defpackage.e4a) r1
            byte r2 = r6.x
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r2 == 0) goto L2c
            if (r2 == r4) goto L24
            if (r2 != r3) goto L1d
            java.lang.Object r6 = r6.y
            r1 = r6
            e4a r1 = (defpackage.e4a) r1
            defpackage.d26.N(r7)
            goto L56
        L1d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            r6 = 0
            return r6
        L24:
            java.lang.Object r2 = r6.y
            e4a r2 = (defpackage.e4a) r2
            defpackage.d26.N(r7)
            goto L3e
        L2c:
            defpackage.d26.N(r7)
            java.lang.Object r7 = r6.A
            snc r7 = (defpackage.snc) r7
            r6.y = r1
            r6.x = r4
            java.lang.Object r7 = r0.i(r7, r6)
            if (r7 == r5) goto L55
            r2 = r1
        L3e:
            snc r7 = (defpackage.snc) r7
            zk4 r4 = defpackage.roc.a
            r2.setValue(r7)
            java.lang.Object r7 = r1.getValue()
            snc r7 = (defpackage.snc) r7
            r6.y = r1
            r6.x = r3
            java.lang.Object r7 = r0.j(r7, r6)
            if (r7 != r5) goto L56
        L55:
            return r5
        L56:
            snc r7 = (defpackage.snc) r7
            zk4 r6 = defpackage.roc.a
            r1.setValue(r7)
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.N(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00da A[RETURN] */
    private final Object O(Object obj) throws Exception {
        fv9 fv9Var = (fv9) this.B;
        byte b = this.x;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        try {
            if (b == 0) {
                d26.N(obj);
                URLConnection uRLConnectionOpenConnection = ((x4d) this.y).a().openConnection();
                uRLConnectionOpenConnection.getClass();
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setRequestProperty("Accept", "application/json");
                for (Map.Entry entry : ((Map) this.z).entrySet()) {
                    httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                int responseCode = httpsURLConnection.getResponseCode();
                if (responseCode == 200) {
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    }
                    bufferedReader.close();
                    inputStream.close();
                    JSONObject jSONObject = new JSONObject(sb.toString());
                    lbc lbcVar = (lbc) this.A;
                    this.x = (byte) 1;
                    if (lbcVar.p(jSONObject, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    this.x = (byte) 2;
                    fv9Var.p("Bad response code: " + responseCode, this);
                    if (woiVar == jc3Var) {
                        return jc3Var;
                    }
                }
            } else {
                if (b != 1 && b != 2 && b != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            this.x = (byte) 3;
            fv9Var.p(message, this);
            if (woiVar == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    private final Object P(Object obj) throws Throwable {
        az3 az3VarC;
        Object obj2;
        z3e z3eVar = (z3e) this.B;
        hc3 hc3Var = (hc3) this.A;
        byte b = this.x;
        byte b2 = 1;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (b != 0) {
            if (b == 1) {
                az3VarC = (az3) this.y;
                d26.N(obj);
            } else {
                if (b != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj2 = this.z;
                d26.N(obj);
            }
            return new k3b(obj2, obj);
        }
        d26.N(obj);
        az3 az3VarC2 = i53.c(hc3Var, null, new d3e(z3eVar, ja3Var, b2), 3);
        az3VarC = i53.c(hc3Var, null, new d3e(z3eVar, ja3Var, (byte) 0), 3);
        this.A = null;
        this.y = az3VarC;
        this.x = (byte) 1;
        obj = az3VarC2.C(this);
        if (obj != jc3Var) {
        }
        return jc3Var;
        this.A = null;
        this.y = null;
        this.z = obj;
        this.x = (byte) 2;
        Object objT = az3VarC.T(this);
        if (objT != jc3Var) {
            Object obj3 = obj;
            obj = objT;
            obj2 = obj3;
            return new k3b(obj2, obj);
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0151 A[LOOP:0: B:17:0x00a6->B:21:0x0151, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x014e A[SYNTHETIC] */
    private final Object Q(Object obj) {
        iqh iqhVarZ;
        Object objS;
        Object objJ;
        ue6 ue6Var;
        e5d e5dVar;
        n5g n5gVar;
        Object value;
        mui muiVar;
        mui muiVar2 = (mui) this.B;
        z3e z3eVar = (z3e) this.A;
        byte b = this.x;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            iqhVarZ = z3eVar.z(muiVar2);
            this.y = iqhVarZ;
            this.x = (byte) 1;
            objS = z3eVar.g.S(this, (Integer) iqhVarZ.e, (Integer) iqhVarZ.f, (String) iqhVarZ.a, (String) iqhVarZ.b, (String) iqhVarZ.c, (String) iqhVarZ.d, (String) iqhVarZ.g);
            if (objS != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            iqh iqhVar = (iqh) this.y;
            d26.N(obj);
            iqhVarZ = iqhVar;
            objS = obj;
        } else {
            if (b != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ue6 ue6Var2 = (ue6) this.z;
            d26.N(obj);
            ue6Var = ue6Var2;
            objJ = obj;
        }
        e5dVar = (e5d) objJ;
        n5gVar = z3eVar.J;
        while (true) {
            value = n5gVar.getValue();
            muiVar = muiVar2;
            if (n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, true, muiVar, false, ue6Var, e5dVar, false, null, null, null, -1, 15519))) {
                return woi.a;
            }
            muiVar2 = muiVar;
        }
        ue6 ue6Var3 = (ue6) objS;
        w6j w6jVar = z3eVar.g;
        String str = (String) iqhVarZ.a;
        String str2 = (String) iqhVarZ.b;
        String str3 = (String) iqhVarZ.c;
        String str4 = (String) iqhVarZ.d;
        Integer num = (Integer) iqhVarZ.e;
        Integer num2 = (Integer) iqhVarZ.f;
        this.y = null;
        this.z = ue6Var3;
        this.x = (byte) 2;
        objJ = w6jVar.j(str, str2, str3, str4, num, num2, this);
        if (objJ != jc3Var) {
            ue6Var = ue6Var3;
            e5dVar = (e5d) objJ;
            n5gVar = z3eVar.J;
            while (true) {
                value = n5gVar.getValue();
                muiVar = muiVar2;
                if (n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, true, muiVar, false, ue6Var, e5dVar, false, null, null, null, -1, 15519))) {
                    return woi.a;
                }
                muiVar2 = muiVar;
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042 A[PHI: r1
      0x0042: PHI (r1v5 java.lang.Integer) = (r1v4 java.lang.Integer), (r1v8 java.lang.Integer) binds: [B:14:0x0038, B:18:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    private final Object R(Object obj) {
        int iIntValue;
        jhh jhhVar = (jhh) this.y;
        byte b = this.x;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            ate ateVar = jhhVar.g;
            String str = (String) this.z;
            this.x = (byte) 1;
            obj = ateVar.k(str, this);
            if (obj != jc3Var) {
            }
            return jc3Var;
        }
        if (b != 1) {
            if (b == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        cze czeVar = (cze) obj;
        Integer num = (Integer) this.A;
        if (num != null) {
            iIntValue = num.intValue();
            if (czeVar == null && o7g.j0(null, czeVar.E)) {
                String str2 = czeVar.d;
                Integer num2 = czeVar.i;
                this.x = (byte) 2;
                Set set = jhh.r;
                if (jhhVar.c(iIntValue, this, num2, str2) == jc3Var) {
                    return jc3Var;
                }
            } else {
                jhhVar.d(new Integer(iIntValue), (String) this.B);
            }
        } else {
            num = czeVar != null ? czeVar.c : null;
            if (num != null) {
                iIntValue = num.intValue();
                if (czeVar == null) {
                    jhhVar.d(new Integer(iIntValue), (String) this.B);
                } else {
                    jhhVar.d(new Integer(iIntValue), (String) this.B);
                }
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0087  */
    /* JADX WARN: Code duplicated, block: B:21:0x0091  */
    /* JADX WARN: Code duplicated, block: B:22:0x0096  */
    /* JADX WARN: Code duplicated, block: B:24:0x009a  */
    /* JADX WARN: Code duplicated, block: B:25:0x009f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private final Object S(Object obj) throws Throwable {
        az3 az3VarC;
        Collection collection;
        ArrayList arrayList;
        HashSet hashSet;
        ArrayList arrayList2;
        int size;
        Object obj2;
        l1i l1iVar;
        hai haiVar;
        qh9 qh9VarF0;
        xhi xhiVar;
        lei leiVar = (lei) this.B;
        hc3 hc3Var = (hc3) this.A;
        byte b = this.x;
        int i = 0;
        Object[] objArr = 0;
        byte b2 = 1;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            az3 az3VarC2 = i53.c(hc3Var, null, new jei(leiVar, ja3Var, objArr == true ? 1 : 0), 3);
            az3VarC = i53.c(hc3Var, null, new jei(leiVar, ja3Var, b2), 3);
            this.A = null;
            this.y = az3VarC;
            this.x = (byte) 1;
            obj = az3VarC2.C(this);
            if (obj != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            az3VarC = (az3) this.y;
            d26.N(obj);
        } else {
            if (b != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            collection = (Collection) this.z;
            d26.N(obj);
        }
        List<hei> listN1 = ql2.n1(ql2.f1(collection, (Iterable) obj), new y8f((byte) 27));
        arrayList = new ArrayList();
        for (hei heiVar : listN1) {
            l1iVar = heiVar.d;
            if (l1iVar != null) {
                qh9VarF0 = e77.e0(l1iVar);
            } else {
                haiVar = heiVar.e;
                if (haiVar != null) {
                    qh9VarF0 = e77.f0(haiVar);
                } else {
                    qh9VarF0 = null;
                }
            }
            if (qh9VarF0 != null) {
                xhiVar = new xhi(qh9VarF0, heiVar.b);
            } else {
                xhiVar = null;
            }
            if (xhiVar != null) {
                arrayList.add(xhiVar);
            }
        }
        hashSet = new HashSet();
        arrayList2 = new ArrayList();
        size = arrayList.size();
        while (i < size) {
            obj2 = arrayList.get(i);
            i++;
            if (hashSet.add(((xhi) obj2).a.a)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
        Collection collection2 = (Collection) obj;
        this.A = null;
        this.y = null;
        this.z = collection2;
        this.x = (byte) 2;
        Object objT = az3VarC.T(this);
        if (objT != jc3Var) {
            obj = objT;
            collection = collection2;
            List<hei> listN2 = ql2.n1(ql2.f1(collection, (Iterable) obj), new y8f((byte) 27));
            arrayList = new ArrayList();
            while (r10.hasNext()) {
                l1iVar = heiVar.d;
                if (l1iVar != null) {
                    qh9VarF0 = e77.e0(l1iVar);
                } else {
                    haiVar = heiVar.e;
                    if (haiVar != null) {
                        qh9VarF0 = e77.f0(haiVar);
                    } else {
                        qh9VarF0 = null;
                    }
                }
                if (qh9VarF0 != null) {
                    xhiVar = new xhi(qh9VarF0, heiVar.b);
                } else {
                    xhiVar = null;
                }
                if (xhiVar != null) {
                    arrayList.add(xhiVar);
                }
            }
            hashSet = new HashSet();
            arrayList2 = new ArrayList();
            size = arrayList.size();
            while (i < size) {
                obj2 = arrayList.get(i);
                i++;
                if (hashSet.add(((xhi) obj2).a.a)) {
                    arrayList2.add(obj2);
                }
            }
            return arrayList2;
        }
        return jc3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
    
        if (r15 != r6) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r14.c(r13) == r6) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        return r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object T(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.z
            ubj r0 = (defpackage.ubj) r0
            java.lang.Object r1 = r14.y
            hc3 r1 = (defpackage.hc3) r1
            byte r2 = r14.x
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r2 == 0) goto L24
            if (r2 == r4) goto L1f
            if (r2 != r3) goto L19
            defpackage.d26.N(r15)     // Catch: java.lang.Throwable -> L63
            goto L60
        L19:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r14)
            return r5
        L1f:
            defpackage.d26.N(r15)     // Catch: java.lang.Throwable -> L52
            r13 = r14
            goto L4f
        L24:
            defpackage.d26.N(r15)
            java.lang.Object r15 = r14.A
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Object r2 = r14.B
            java.lang.String r2 = (java.lang.String) r2
            vbj r7 = r0.a     // Catch: java.lang.Throwable -> L52
            r14.y = r1     // Catch: java.lang.Throwable -> L52
            r14.x = r4     // Catch: java.lang.Throwable -> L52
            bm2 r8 = r7.a     // Catch: java.lang.Throwable -> L52
            qo6 r9 = defpackage.qo6.c     // Catch: java.lang.Throwable -> L52
            java.lang.String r10 = "oauth/logout"
            rdi r11 = new rdi     // Catch: java.lang.Throwable -> L52
            r1 = 5
            r11.<init>(r2, r15, r1)     // Catch: java.lang.Throwable -> L52
            xdi r12 = new xdi     // Catch: java.lang.Throwable -> L52
            r15 = 11
            r12.<init>(r8, r15)     // Catch: java.lang.Throwable -> L52
            r13 = r14
            java.lang.Object r15 = r8.e(r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L53
            if (r15 == r6) goto L5f
        L4f:
            pbd r15 = (defpackage.pbd) r15     // Catch: java.lang.Throwable -> L53
            goto L53
        L52:
            r13 = r14
        L53:
            b3k r14 = r0.b     // Catch: java.lang.Throwable -> L63
            r13.y = r5     // Catch: java.lang.Throwable -> L63
            r13.x = r3     // Catch: java.lang.Throwable -> L63
            java.lang.Object r14 = r14.c(r13)     // Catch: java.lang.Throwable -> L63
            if (r14 != r6) goto L60
        L5f:
            return r6
        L60:
            woi r14 = defpackage.woi.a     // Catch: java.lang.Throwable -> L63
            goto L6b
        L63:
            r0 = move-exception
            r14 = r0
            acd r15 = new acd
            r15.<init>(r14)
            r14 = r15
        L6b:
            dcd r15 = new dcd
            r15.<init>(r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.T(java.lang.Object):java.lang.Object");
    }

    public static final j27 U(String str, gt5 gt5Var) {
        for (tp9 tp9Var : vp9.b) {
            if (tp9Var.a.equals(str)) {
                String strConcat = tp9Var.c;
                if (!strConcat.equals("1") && !strConcat.equals("0")) {
                    strConcat = "p.".concat(strConcat);
                }
                return new j27("SELECT p.* FROM " + gt5Var.j(tp9Var) + " p JOIN temp.mirror_changed c ON c.isMovie = " + strConcat + " AND c.id = p." + tp9Var.d);
            }
        }
        vbd.m("Collection contains no element matching the predicate.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x013b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0165  */
    /* JADX WARN: Code duplicated, block: B:33:0x0193  */
    /* JADX WARN: Code duplicated, block: B:36:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:39:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:43:0x0231  */
    /* JADX WARN: Code duplicated, block: B:46:0x0275  */
    /* JADX WARN: Code duplicated, block: B:50:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object V(sp9 sp9Var, gt5 gt5Var, la3 la3Var) {
        up9 up9Var;
        List list;
        Object objM0;
        sp9 sp9Var2;
        gt5 gt5Var2;
        List list2;
        List list3;
        Object objM1;
        gt5 gt5Var3;
        List list4;
        List list5;
        Object objM2;
        List list6;
        gt5 gt5Var4;
        List list7;
        List list8;
        List list9;
        Object objM3;
        gt5 gt5Var5;
        List list10;
        sp9 sp9Var3;
        List list11;
        Object objM4;
        List list12;
        gt5 gt5Var6;
        List list13;
        sp9 sp9Var4;
        List list14;
        List list15;
        List list16;
        List list17;
        gt5 gt5Var7;
        Object objM5;
        List list18;
        gt5 gt5Var8;
        sp9 sp9Var5;
        List list19;
        List list20;
        jc3 jc3Var;
        Object objM6;
        gt5 gt5Var9;
        List list21;
        List list22;
        List list23;
        List list24;
        List list25;
        List list26;
        List list27;
        List list28;
        Object objM7;
        List list29;
        List list30;
        List list31;
        List list32;
        sp9 sp9Var6 = sp9Var;
        gt5 gt5Var10 = gt5Var;
        if (la3Var instanceof up9) {
            up9Var = (up9) la3Var;
            int i = up9Var.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                up9Var.G = i - Integer.MIN_VALUE;
            } else {
                up9Var = new up9(la3Var);
            }
        } else {
            up9Var = new up9(la3Var);
        }
        Object objM8 = up9Var.F;
        int i2 = up9Var.G;
        byte b = 4;
        byte b2 = 3;
        byte b3 = 5;
        byte b4 = 0;
        byte b5 = 1;
        ja3 ja3Var = null;
        jc3 jc3Var2 = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objM8);
                j27 j27VarU = U("mirror_movies", gt5Var10);
                up9Var.v = sp9Var6;
                up9Var.w = gt5Var10;
                up9Var.G = 1;
                String str = (String) j27VarU.t;
                objM8 = leg.M0(up9Var, new rp9(str, j27VarU, ja3Var, b3), sp9Var6.a, true, false);
                if (objM8 != jc3Var2) {
                    list = (List) objM8;
                    j27 j27VarU2 = U("mirror_shows", gt5Var10);
                    up9Var.v = sp9Var6;
                    up9Var.w = gt5Var10;
                    up9Var.x = list;
                    up9Var.G = 2;
                    String str2 = (String) j27VarU2.t;
                    objM0 = leg.M0(up9Var, new rp9(str2, j27VarU2, ja3Var, b3), sp9Var6.a, true, false);
                    if (objM0 != jc3Var2) {
                        sp9Var2 = sp9Var6;
                        gt5Var2 = gt5Var10;
                        list2 = list;
                        objM8 = objM0;
                        list3 = (List) objM8;
                        j27 j27VarU3 = U("mirror_seasons", gt5Var2);
                        up9Var.v = sp9Var2;
                        up9Var.w = gt5Var2;
                        up9Var.x = list2;
                        up9Var.y = list3;
                        up9Var.G = 3;
                        sp9Var2.getClass();
                        String str3 = (String) j27VarU3.t;
                        objM1 = leg.M0(up9Var, new rp9(str3, j27VarU3, ja3Var, b), sp9Var2.a, true, false);
                        if (objM1 != jc3Var2) {
                            gt5Var3 = gt5Var2;
                            list4 = list3;
                            objM8 = objM1;
                            list5 = (List) objM8;
                            j27 j27VarU4 = U("mirror_episodes", gt5Var3);
                            up9Var.v = sp9Var2;
                            up9Var.w = gt5Var3;
                            up9Var.x = list2;
                            up9Var.y = list4;
                            up9Var.z = list5;
                            up9Var.G = 4;
                            sp9Var2.getClass();
                            String str4 = (String) j27VarU4.t;
                            objM2 = leg.M0(up9Var, new rp9(str4, j27VarU4, ja3Var, b4), sp9Var2.a, true, false);
                            if (objM2 != jc3Var2) {
                                gt5 gt5Var11 = gt5Var3;
                                list6 = list4;
                                gt5Var4 = gt5Var11;
                                list7 = list2;
                                list8 = list5;
                                objM8 = objM2;
                                list9 = (List) objM8;
                                j27 j27VarU5 = U("mirror_plays", gt5Var4);
                                up9Var.v = sp9Var2;
                                up9Var.w = gt5Var4;
                                up9Var.x = list7;
                                up9Var.y = list6;
                                up9Var.z = list8;
                                up9Var.A = list9;
                                up9Var.G = 5;
                                sp9Var2.getClass();
                                String str5 = (String) j27VarU5.t;
                                objM3 = leg.M0(up9Var, new rp9(str5, j27VarU5, ja3Var, b2), sp9Var2.a, true, false);
                                if (objM3 != jc3Var2) {
                                    gt5Var5 = gt5Var4;
                                    list10 = list9;
                                    objM8 = objM3;
                                    sp9Var3 = sp9Var2;
                                    list11 = (List) objM8;
                                    j27 j27VarU6 = U("mirror_collected", gt5Var5);
                                    up9Var.v = sp9Var3;
                                    up9Var.w = gt5Var5;
                                    up9Var.x = list7;
                                    up9Var.y = list6;
                                    up9Var.z = list8;
                                    up9Var.A = list10;
                                    up9Var.B = list11;
                                    up9Var.G = 6;
                                    String str6 = (String) j27VarU6.t;
                                    objM4 = leg.M0(up9Var, new rp9(str6, j27VarU6, ja3Var, b5), sp9Var3.a, true, false);
                                    if (objM4 != jc3Var2) {
                                        List list33 = list6;
                                        list12 = list10;
                                        gt5Var6 = gt5Var5;
                                        list13 = list33;
                                        sp9Var4 = sp9Var3;
                                        list14 = list7;
                                        list15 = list8;
                                        list16 = list11;
                                        objM8 = objM4;
                                        list17 = (List) objM8;
                                        j27 j27VarU7 = U("mirror_favourites", gt5Var6);
                                        up9Var.v = sp9Var4;
                                        up9Var.w = gt5Var6;
                                        up9Var.x = list14;
                                        up9Var.y = list13;
                                        up9Var.z = list15;
                                        up9Var.A = list12;
                                        up9Var.B = list16;
                                        up9Var.C = list17;
                                        up9Var.G = 7;
                                        String str7 = (String) j27VarU7.t;
                                        gt5Var7 = gt5Var6;
                                        objM5 = leg.M0(up9Var, new rp9(str7, j27VarU7, ja3Var, b5), sp9Var4.a, true, false);
                                        if (objM5 != jc3Var2) {
                                            objM8 = objM5;
                                            list18 = list17;
                                            gt5Var8 = gt5Var7;
                                            sp9Var5 = sp9Var4;
                                            list19 = (List) objM8;
                                            j27 j27VarU8 = U("mirror_hidden", gt5Var8);
                                            up9Var.v = sp9Var5;
                                            up9Var.w = gt5Var8;
                                            up9Var.x = list14;
                                            up9Var.y = list13;
                                            up9Var.z = list15;
                                            up9Var.A = list12;
                                            up9Var.B = list16;
                                            up9Var.C = list18;
                                            up9Var.D = list19;
                                            up9Var.G = 8;
                                            sp9Var5.getClass();
                                            String str8 = (String) j27VarU8.t;
                                            list20 = list18;
                                            jc3Var = jc3Var2;
                                            objM6 = leg.M0(up9Var, new xh((Object) str8, (Object) j27VarU8, (Object) sp9Var5, ja3Var, (byte) 19), sp9Var5.a, true, false);
                                            if (objM6 != jc3Var) {
                                                return jc3Var;
                                            }
                                            gt5Var9 = gt5Var8;
                                            list21 = list15;
                                            list22 = list16;
                                            list23 = list19;
                                            objM8 = objM6;
                                            list24 = list13;
                                            list25 = list12;
                                            list26 = list20;
                                            list27 = (List) objM8;
                                            j27 j27VarU9 = U("mirror_notes", gt5Var9);
                                            up9Var.v = null;
                                            up9Var.w = null;
                                            up9Var.x = list14;
                                            up9Var.y = list24;
                                            up9Var.z = list21;
                                            up9Var.A = list25;
                                            up9Var.B = list22;
                                            up9Var.C = list26;
                                            up9Var.D = list23;
                                            up9Var.E = list27;
                                            up9Var.G = 9;
                                            sp9Var5.getClass();
                                            String str9 = (String) j27VarU9.t;
                                            list28 = list23;
                                            objM7 = leg.M0(up9Var, new rp9(str9, j27VarU9, ja3Var, (byte) 2), sp9Var5.a, true, false);
                                            if (objM7 == jc3Var) {
                                                return jc3Var;
                                            }
                                            list29 = list27;
                                            list30 = list14;
                                            list31 = list24;
                                            list32 = list28;
                                            objM8 = objM7;
                                            return new qr7(list30, list31, list21, list25, list22, list26, list32, list29, (List) objM8);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var2;
            case 1:
                gt5 gt5Var12 = up9Var.w;
                sp9 sp9Var7 = up9Var.v;
                d26.N(objM8);
                gt5Var10 = gt5Var12;
                sp9Var6 = sp9Var7;
                list = (List) objM8;
                j27 j27VarU10 = U("mirror_shows", gt5Var10);
                up9Var.v = sp9Var6;
                up9Var.w = gt5Var10;
                up9Var.x = list;
                up9Var.G = 2;
                String str10 = (String) j27VarU10.t;
                objM0 = leg.M0(up9Var, new rp9(str10, j27VarU10, ja3Var, b3), sp9Var6.a, true, false);
                if (objM0 != jc3Var2) {
                    sp9Var2 = sp9Var6;
                    gt5Var2 = gt5Var10;
                    list2 = list;
                    objM8 = objM0;
                    list3 = (List) objM8;
                    j27 j27VarU11 = U("mirror_seasons", gt5Var2);
                    up9Var.v = sp9Var2;
                    up9Var.w = gt5Var2;
                    up9Var.x = list2;
                    up9Var.y = list3;
                    up9Var.G = 3;
                    sp9Var2.getClass();
                    String str11 = (String) j27VarU11.t;
                    objM1 = leg.M0(up9Var, new rp9(str11, j27VarU11, ja3Var, b), sp9Var2.a, true, false);
                    if (objM1 != jc3Var2) {
                        gt5Var3 = gt5Var2;
                        list4 = list3;
                        objM8 = objM1;
                        list5 = (List) objM8;
                        j27 j27VarU12 = U("mirror_episodes", gt5Var3);
                        up9Var.v = sp9Var2;
                        up9Var.w = gt5Var3;
                        up9Var.x = list2;
                        up9Var.y = list4;
                        up9Var.z = list5;
                        up9Var.G = 4;
                        sp9Var2.getClass();
                        String str12 = (String) j27VarU12.t;
                        objM2 = leg.M0(up9Var, new rp9(str12, j27VarU12, ja3Var, b4), sp9Var2.a, true, false);
                        if (objM2 != jc3Var2) {
                            gt5 gt5Var13 = gt5Var3;
                            list6 = list4;
                            gt5Var4 = gt5Var13;
                            list7 = list2;
                            list8 = list5;
                            objM8 = objM2;
                            list9 = (List) objM8;
                            j27 j27VarU13 = U("mirror_plays", gt5Var4);
                            up9Var.v = sp9Var2;
                            up9Var.w = gt5Var4;
                            up9Var.x = list7;
                            up9Var.y = list6;
                            up9Var.z = list8;
                            up9Var.A = list9;
                            up9Var.G = 5;
                            sp9Var2.getClass();
                            String str13 = (String) j27VarU13.t;
                            objM3 = leg.M0(up9Var, new rp9(str13, j27VarU13, ja3Var, b2), sp9Var2.a, true, false);
                            if (objM3 != jc3Var2) {
                                gt5Var5 = gt5Var4;
                                list10 = list9;
                                objM8 = objM3;
                                sp9Var3 = sp9Var2;
                                list11 = (List) objM8;
                                j27 j27VarU14 = U("mirror_collected", gt5Var5);
                                up9Var.v = sp9Var3;
                                up9Var.w = gt5Var5;
                                up9Var.x = list7;
                                up9Var.y = list6;
                                up9Var.z = list8;
                                up9Var.A = list10;
                                up9Var.B = list11;
                                up9Var.G = 6;
                                String str14 = (String) j27VarU14.t;
                                objM4 = leg.M0(up9Var, new rp9(str14, j27VarU14, ja3Var, b5), sp9Var3.a, true, false);
                                if (objM4 != jc3Var2) {
                                    List list34 = list6;
                                    list12 = list10;
                                    gt5Var6 = gt5Var5;
                                    list13 = list34;
                                    sp9Var4 = sp9Var3;
                                    list14 = list7;
                                    list15 = list8;
                                    list16 = list11;
                                    objM8 = objM4;
                                    list17 = (List) objM8;
                                    j27 j27VarU15 = U("mirror_favourites", gt5Var6);
                                    up9Var.v = sp9Var4;
                                    up9Var.w = gt5Var6;
                                    up9Var.x = list14;
                                    up9Var.y = list13;
                                    up9Var.z = list15;
                                    up9Var.A = list12;
                                    up9Var.B = list16;
                                    up9Var.C = list17;
                                    up9Var.G = 7;
                                    String str15 = (String) j27VarU15.t;
                                    gt5Var7 = gt5Var6;
                                    objM5 = leg.M0(up9Var, new rp9(str15, j27VarU15, ja3Var, b5), sp9Var4.a, true, false);
                                    if (objM5 != jc3Var2) {
                                        objM8 = objM5;
                                        list18 = list17;
                                        gt5Var8 = gt5Var7;
                                        sp9Var5 = sp9Var4;
                                        list19 = (List) objM8;
                                        j27 j27VarU16 = U("mirror_hidden", gt5Var8);
                                        up9Var.v = sp9Var5;
                                        up9Var.w = gt5Var8;
                                        up9Var.x = list14;
                                        up9Var.y = list13;
                                        up9Var.z = list15;
                                        up9Var.A = list12;
                                        up9Var.B = list16;
                                        up9Var.C = list18;
                                        up9Var.D = list19;
                                        up9Var.G = 8;
                                        sp9Var5.getClass();
                                        String str16 = (String) j27VarU16.t;
                                        list20 = list18;
                                        jc3Var = jc3Var2;
                                        objM6 = leg.M0(up9Var, new xh((Object) str16, (Object) j27VarU16, (Object) sp9Var5, ja3Var, (byte) 19), sp9Var5.a, true, false);
                                        if (objM6 != jc3Var) {
                                            return jc3Var;
                                        }
                                        gt5Var9 = gt5Var8;
                                        list21 = list15;
                                        list22 = list16;
                                        list23 = list19;
                                        objM8 = objM6;
                                        list24 = list13;
                                        list25 = list12;
                                        list26 = list20;
                                        list27 = (List) objM8;
                                        j27 j27VarU17 = U("mirror_notes", gt5Var9);
                                        up9Var.v = null;
                                        up9Var.w = null;
                                        up9Var.x = list14;
                                        up9Var.y = list24;
                                        up9Var.z = list21;
                                        up9Var.A = list25;
                                        up9Var.B = list22;
                                        up9Var.C = list26;
                                        up9Var.D = list23;
                                        up9Var.E = list27;
                                        up9Var.G = 9;
                                        sp9Var5.getClass();
                                        String str17 = (String) j27VarU17.t;
                                        list28 = list23;
                                        objM7 = leg.M0(up9Var, new rp9(str17, j27VarU17, ja3Var, (byte) 2), sp9Var5.a, true, false);
                                        if (objM7 == jc3Var) {
                                            return jc3Var;
                                        }
                                        list29 = list27;
                                        list30 = list14;
                                        list31 = list24;
                                        list32 = list28;
                                        objM8 = objM7;
                                        return new qr7(list30, list31, list21, list25, list22, list26, list32, list29, (List) objM8);
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var2;
            case 2:
                List list35 = up9Var.x;
                gt5 gt5Var14 = up9Var.w;
                sp9 sp9Var8 = up9Var.v;
                d26.N(objM8);
                list2 = list35;
                gt5Var2 = gt5Var14;
                sp9Var2 = sp9Var8;
                list3 = (List) objM8;
                j27 j27VarU18 = U("mirror_seasons", gt5Var2);
                up9Var.v = sp9Var2;
                up9Var.w = gt5Var2;
                up9Var.x = list2;
                up9Var.y = list3;
                up9Var.G = 3;
                sp9Var2.getClass();
                String str18 = (String) j27VarU18.t;
                objM1 = leg.M0(up9Var, new rp9(str18, j27VarU18, ja3Var, b), sp9Var2.a, true, false);
                if (objM1 != jc3Var2) {
                    gt5Var3 = gt5Var2;
                    list4 = list3;
                    objM8 = objM1;
                    list5 = (List) objM8;
                    j27 j27VarU19 = U("mirror_episodes", gt5Var3);
                    up9Var.v = sp9Var2;
                    up9Var.w = gt5Var3;
                    up9Var.x = list2;
                    up9Var.y = list4;
                    up9Var.z = list5;
                    up9Var.G = 4;
                    sp9Var2.getClass();
                    String str19 = (String) j27VarU19.t;
                    objM2 = leg.M0(up9Var, new rp9(str19, j27VarU19, ja3Var, b4), sp9Var2.a, true, false);
                    if (objM2 != jc3Var2) {
                        gt5 gt5Var15 = gt5Var3;
                        list6 = list4;
                        gt5Var4 = gt5Var15;
                        list7 = list2;
                        list8 = list5;
                        objM8 = objM2;
                        list9 = (List) objM8;
                        j27 j27VarU110 = U("mirror_plays", gt5Var4);
                        up9Var.v = sp9Var2;
                        up9Var.w = gt5Var4;
                        up9Var.x = list7;
                        up9Var.y = list6;
                        up9Var.z = list8;
                        up9Var.A = list9;
                        up9Var.G = 5;
                        sp9Var2.getClass();
                        String str110 = (String) j27VarU110.t;
                        objM3 = leg.M0(up9Var, new rp9(str110, j27VarU110, ja3Var, b2), sp9Var2.a, true, false);
                        if (objM3 != jc3Var2) {
                            gt5Var5 = gt5Var4;
                            list10 = list9;
                            objM8 = objM3;
                            sp9Var3 = sp9Var2;
                            list11 = (List) objM8;
                            j27 j27VarU111 = U("mirror_collected", gt5Var5);
                            up9Var.v = sp9Var3;
                            up9Var.w = gt5Var5;
                            up9Var.x = list7;
                            up9Var.y = list6;
                            up9Var.z = list8;
                            up9Var.A = list10;
                            up9Var.B = list11;
                            up9Var.G = 6;
                            String str111 = (String) j27VarU111.t;
                            objM4 = leg.M0(up9Var, new rp9(str111, j27VarU111, ja3Var, b5), sp9Var3.a, true, false);
                            if (objM4 != jc3Var2) {
                                List list36 = list6;
                                list12 = list10;
                                gt5Var6 = gt5Var5;
                                list13 = list36;
                                sp9Var4 = sp9Var3;
                                list14 = list7;
                                list15 = list8;
                                list16 = list11;
                                objM8 = objM4;
                                list17 = (List) objM8;
                                j27 j27VarU112 = U("mirror_favourites", gt5Var6);
                                up9Var.v = sp9Var4;
                                up9Var.w = gt5Var6;
                                up9Var.x = list14;
                                up9Var.y = list13;
                                up9Var.z = list15;
                                up9Var.A = list12;
                                up9Var.B = list16;
                                up9Var.C = list17;
                                up9Var.G = 7;
                                String str112 = (String) j27VarU112.t;
                                gt5Var7 = gt5Var6;
                                objM5 = leg.M0(up9Var, new rp9(str112, j27VarU112, ja3Var, b5), sp9Var4.a, true, false);
                                if (objM5 != jc3Var2) {
                                    objM8 = objM5;
                                    list18 = list17;
                                    gt5Var8 = gt5Var7;
                                    sp9Var5 = sp9Var4;
                                    list19 = (List) objM8;
                                    j27 j27VarU113 = U("mirror_hidden", gt5Var8);
                                    up9Var.v = sp9Var5;
                                    up9Var.w = gt5Var8;
                                    up9Var.x = list14;
                                    up9Var.y = list13;
                                    up9Var.z = list15;
                                    up9Var.A = list12;
                                    up9Var.B = list16;
                                    up9Var.C = list18;
                                    up9Var.D = list19;
                                    up9Var.G = 8;
                                    sp9Var5.getClass();
                                    String str113 = (String) j27VarU113.t;
                                    list20 = list18;
                                    jc3Var = jc3Var2;
                                    objM6 = leg.M0(up9Var, new xh((Object) str113, (Object) j27VarU113, (Object) sp9Var5, ja3Var, (byte) 19), sp9Var5.a, true, false);
                                    if (objM6 != jc3Var) {
                                        return jc3Var;
                                    }
                                    gt5Var9 = gt5Var8;
                                    list21 = list15;
                                    list22 = list16;
                                    list23 = list19;
                                    objM8 = objM6;
                                    list24 = list13;
                                    list25 = list12;
                                    list26 = list20;
                                    list27 = (List) objM8;
                                    j27 j27VarU114 = U("mirror_notes", gt5Var9);
                                    up9Var.v = null;
                                    up9Var.w = null;
                                    up9Var.x = list14;
                                    up9Var.y = list24;
                                    up9Var.z = list21;
                                    up9Var.A = list25;
                                    up9Var.B = list22;
                                    up9Var.C = list26;
                                    up9Var.D = list23;
                                    up9Var.E = list27;
                                    up9Var.G = 9;
                                    sp9Var5.getClass();
                                    String str114 = (String) j27VarU114.t;
                                    list28 = list23;
                                    objM7 = leg.M0(up9Var, new rp9(str114, j27VarU114, ja3Var, (byte) 2), sp9Var5.a, true, false);
                                    if (objM7 == jc3Var) {
                                        return jc3Var;
                                    }
                                    list29 = list27;
                                    list30 = list14;
                                    list31 = list24;
                                    list32 = list28;
                                    objM8 = objM7;
                                    return new qr7(list30, list31, list21, list25, list22, list26, list32, list29, (List) objM8);
                                }
                            }
                        }
                    }
                }
                return jc3Var2;
            case 3:
                list4 = up9Var.y;
                list2 = up9Var.x;
                gt5Var3 = up9Var.w;
                sp9Var2 = up9Var.v;
                d26.N(objM8);
                list5 = (List) objM8;
                j27 j27VarU115 = U("mirror_episodes", gt5Var3);
                up9Var.v = sp9Var2;
                up9Var.w = gt5Var3;
                up9Var.x = list2;
                up9Var.y = list4;
                up9Var.z = list5;
                up9Var.G = 4;
                sp9Var2.getClass();
                String str115 = (String) j27VarU115.t;
                objM2 = leg.M0(up9Var, new rp9(str115, j27VarU115, ja3Var, b4), sp9Var2.a, true, false);
                if (objM2 != jc3Var2) {
                    gt5 gt5Var16 = gt5Var3;
                    list6 = list4;
                    gt5Var4 = gt5Var16;
                    list7 = list2;
                    list8 = list5;
                    objM8 = objM2;
                    list9 = (List) objM8;
                    j27 j27VarU116 = U("mirror_plays", gt5Var4);
                    up9Var.v = sp9Var2;
                    up9Var.w = gt5Var4;
                    up9Var.x = list7;
                    up9Var.y = list6;
                    up9Var.z = list8;
                    up9Var.A = list9;
                    up9Var.G = 5;
                    sp9Var2.getClass();
                    String str116 = (String) j27VarU116.t;
                    objM3 = leg.M0(up9Var, new rp9(str116, j27VarU116, ja3Var, b2), sp9Var2.a, true, false);
                    if (objM3 != jc3Var2) {
                        gt5Var5 = gt5Var4;
                        list10 = list9;
                        objM8 = objM3;
                        sp9Var3 = sp9Var2;
                        list11 = (List) objM8;
                        j27 j27VarU117 = U("mirror_collected", gt5Var5);
                        up9Var.v = sp9Var3;
                        up9Var.w = gt5Var5;
                        up9Var.x = list7;
                        up9Var.y = list6;
                        up9Var.z = list8;
                        up9Var.A = list10;
                        up9Var.B = list11;
                        up9Var.G = 6;
                        String str117 = (String) j27VarU117.t;
                        objM4 = leg.M0(up9Var, new rp9(str117, j27VarU117, ja3Var, b5), sp9Var3.a, true, false);
                        if (objM4 != jc3Var2) {
                            List list37 = list6;
                            list12 = list10;
                            gt5Var6 = gt5Var5;
                            list13 = list37;
                            sp9Var4 = sp9Var3;
                            list14 = list7;
                            list15 = list8;
                            list16 = list11;
                            objM8 = objM4;
                            list17 = (List) objM8;
                            j27 j27VarU118 = U("mirror_favourites", gt5Var6);
                            up9Var.v = sp9Var4;
                            up9Var.w = gt5Var6;
                            up9Var.x = list14;
                            up9Var.y = list13;
                            up9Var.z = list15;
                            up9Var.A = list12;
                            up9Var.B = list16;
                            up9Var.C = list17;
                            up9Var.G = 7;
                            String str118 = (String) j27VarU118.t;
                            gt5Var7 = gt5Var6;
                            objM5 = leg.M0(up9Var, new rp9(str118, j27VarU118, ja3Var, b5), sp9Var4.a, true, false);
                            if (objM5 != jc3Var2) {
                                objM8 = objM5;
                                list18 = list17;
                                gt5Var8 = gt5Var7;
                                sp9Var5 = sp9Var4;
                                list19 = (List) objM8;
                                j27 j27VarU119 = U("mirror_hidden", gt5Var8);
                                up9Var.v = sp9Var5;
                                up9Var.w = gt5Var8;
                                up9Var.x = list14;
                                up9Var.y = list13;
                                up9Var.z = list15;
                                up9Var.A = list12;
                                up9Var.B = list16;
                                up9Var.C = list18;
                                up9Var.D = list19;
                                up9Var.G = 8;
                                sp9Var5.getClass();
                                String str119 = (String) j27VarU119.t;
                                list20 = list18;
                                jc3Var = jc3Var2;
                                objM6 = leg.M0(up9Var, new xh((Object) str119, (Object) j27VarU119, (Object) sp9Var5, ja3Var, (byte) 19), sp9Var5.a, true, false);
                                if (objM6 != jc3Var) {
                                    return jc3Var;
                                }
                                gt5Var9 = gt5Var8;
                                list21 = list15;
                                list22 = list16;
                                list23 = list19;
                                objM8 = objM6;
                                list24 = list13;
                                list25 = list12;
                                list26 = list20;
                                list27 = (List) objM8;
                                j27 j27VarU1110 = U("mirror_notes", gt5Var9);
                                up9Var.v = null;
                                up9Var.w = null;
                                up9Var.x = list14;
                                up9Var.y = list24;
                                up9Var.z = list21;
                                up9Var.A = list25;
                                up9Var.B = list22;
                                up9Var.C = list26;
                                up9Var.D = list23;
                                up9Var.E = list27;
                                up9Var.G = 9;
                                sp9Var5.getClass();
                                String str1110 = (String) j27VarU1110.t;
                                list28 = list23;
                                objM7 = leg.M0(up9Var, new rp9(str1110, j27VarU1110, ja3Var, (byte) 2), sp9Var5.a, true, false);
                                if (objM7 == jc3Var) {
                                    return jc3Var;
                                }
                                list29 = list27;
                                list30 = list14;
                                list31 = list24;
                                list32 = list28;
                                objM8 = objM7;
                                return new qr7(list30, list31, list21, list25, list22, list26, list32, list29, (List) objM8);
                            }
                        }
                    }
                }
                return jc3Var2;
            case 4:
                List list38 = up9Var.z;
                List list39 = up9Var.y;
                List list40 = up9Var.x;
                gt5 gt5Var17 = up9Var.w;
                sp9Var2 = up9Var.v;
                d26.N(objM8);
                list8 = list38;
                gt5Var4 = gt5Var17;
                list7 = list40;
                list6 = list39;
                list9 = (List) objM8;
                j27 j27VarU1111 = U("mirror_plays", gt5Var4);
                up9Var.v = sp9Var2;
                up9Var.w = gt5Var4;
                up9Var.x = list7;
                up9Var.y = list6;
                up9Var.z = list8;
                up9Var.A = list9;
                up9Var.G = 5;
                sp9Var2.getClass();
                String str1111 = (String) j27VarU1111.t;
                objM3 = leg.M0(up9Var, new rp9(str1111, j27VarU1111, ja3Var, b2), sp9Var2.a, true, false);
                if (objM3 != jc3Var2) {
                    gt5Var5 = gt5Var4;
                    list10 = list9;
                    objM8 = objM3;
                    sp9Var3 = sp9Var2;
                    list11 = (List) objM8;
                    j27 j27VarU1112 = U("mirror_collected", gt5Var5);
                    up9Var.v = sp9Var3;
                    up9Var.w = gt5Var5;
                    up9Var.x = list7;
                    up9Var.y = list6;
                    up9Var.z = list8;
                    up9Var.A = list10;
                    up9Var.B = list11;
                    up9Var.G = 6;
                    String str1112 = (String) j27VarU1112.t;
                    objM4 = leg.M0(up9Var, new rp9(str1112, j27VarU1112, ja3Var, b5), sp9Var3.a, true, false);
                    if (objM4 != jc3Var2) {
                        List list310 = list6;
                        list12 = list10;
                        gt5Var6 = gt5Var5;
                        list13 = list310;
                        sp9Var4 = sp9Var3;
                        list14 = list7;
                        list15 = list8;
                        list16 = list11;
                        objM8 = objM4;
                        list17 = (List) objM8;
                        j27 j27VarU1113 = U("mirror_favourites", gt5Var6);
                        up9Var.v = sp9Var4;
                        up9Var.w = gt5Var6;
                        up9Var.x = list14;
                        up9Var.y = list13;
                        up9Var.z = list15;
                        up9Var.A = list12;
                        up9Var.B = list16;
                        up9Var.C = list17;
                        up9Var.G = 7;
                        String str1113 = (String) j27VarU1113.t;
                        gt5Var7 = gt5Var6;
                        objM5 = leg.M0(up9Var, new rp9(str1113, j27VarU1113, ja3Var, b5), sp9Var4.a, true, false);
                        if (objM5 != jc3Var2) {
                            objM8 = objM5;
                            list18 = list17;
                            gt5Var8 = gt5Var7;
                            sp9Var5 = sp9Var4;
                            list19 = (List) objM8;
                            j27 j27VarU1114 = U("mirror_hidden", gt5Var8);
                            up9Var.v = sp9Var5;
                            up9Var.w = gt5Var8;
                            up9Var.x = list14;
                            up9Var.y = list13;
                            up9Var.z = list15;
                            up9Var.A = list12;
                            up9Var.B = list16;
                            up9Var.C = list18;
                            up9Var.D = list19;
                            up9Var.G = 8;
                            sp9Var5.getClass();
                            String str1114 = (String) j27VarU1114.t;
                            list20 = list18;
                            jc3Var = jc3Var2;
                            objM6 = leg.M0(up9Var, new xh((Object) str1114, (Object) j27VarU1114, (Object) sp9Var5, ja3Var, (byte) 19), sp9Var5.a, true, false);
                            if (objM6 != jc3Var) {
                                return jc3Var;
                            }
                            gt5Var9 = gt5Var8;
                            list21 = list15;
                            list22 = list16;
                            list23 = list19;
                            objM8 = objM6;
                            list24 = list13;
                            list25 = list12;
                            list26 = list20;
                            list27 = (List) objM8;
                            j27 j27VarU1115 = U("mirror_notes", gt5Var9);
                            up9Var.v = null;
                            up9Var.w = null;
                            up9Var.x = list14;
                            up9Var.y = list24;
                            up9Var.z = list21;
                            up9Var.A = list25;
                            up9Var.B = list22;
                            up9Var.C = list26;
                            up9Var.D = list23;
                            up9Var.E = list27;
                            up9Var.G = 9;
                            sp9Var5.getClass();
                            String str1115 = (String) j27VarU1115.t;
                            list28 = list23;
                            objM7 = leg.M0(up9Var, new rp9(str1115, j27VarU1115, ja3Var, (byte) 2), sp9Var5.a, true, false);
                            if (objM7 == jc3Var) {
                                return jc3Var;
                            }
                            list29 = list27;
                            list30 = list14;
                            list31 = list24;
                            list32 = list28;
                            objM8 = objM7;
                            return new qr7(list30, list31, list21, list25, list22, list26, list32, list29, (List) objM8);
                        }
                    }
                }
                return jc3Var2;
            case 5:
                list10 = up9Var.A;
                list8 = up9Var.z;
                list6 = up9Var.y;
                list7 = up9Var.x;
                gt5Var5 = up9Var.w;
                sp9Var3 = up9Var.v;
                d26.N(objM8);
                list11 = (List) objM8;
                j27 j27VarU1116 = U("mirror_collected", gt5Var5);
                up9Var.v = sp9Var3;
                up9Var.w = gt5Var5;
                up9Var.x = list7;
                up9Var.y = list6;
                up9Var.z = list8;
                up9Var.A = list10;
                up9Var.B = list11;
                up9Var.G = 6;
                String str1116 = (String) j27VarU1116.t;
                objM4 = leg.M0(up9Var, new rp9(str1116, j27VarU1116, ja3Var, b5), sp9Var3.a, true, false);
                if (objM4 != jc3Var2) {
                    List list311 = list6;
                    list12 = list10;
                    gt5Var6 = gt5Var5;
                    list13 = list311;
                    sp9Var4 = sp9Var3;
                    list14 = list7;
                    list15 = list8;
                    list16 = list11;
                    objM8 = objM4;
                    list17 = (List) objM8;
                    j27 j27VarU1117 = U("mirror_favourites", gt5Var6);
                    up9Var.v = sp9Var4;
                    up9Var.w = gt5Var6;
                    up9Var.x = list14;
                    up9Var.y = list13;
                    up9Var.z = list15;
                    up9Var.A = list12;
                    up9Var.B = list16;
                    up9Var.C = list17;
                    up9Var.G = 7;
                    String str1117 = (String) j27VarU1117.t;
                    gt5Var7 = gt5Var6;
                    objM5 = leg.M0(up9Var, new rp9(str1117, j27VarU1117, ja3Var, b5), sp9Var4.a, true, false);
                    if (objM5 != jc3Var2) {
                        objM8 = objM5;
                        list18 = list17;
                        gt5Var8 = gt5Var7;
                        sp9Var5 = sp9Var4;
                        list19 = (List) objM8;
                        j27 j27VarU1118 = U("mirror_hidden", gt5Var8);
                        up9Var.v = sp9Var5;
                        up9Var.w = gt5Var8;
                        up9Var.x = list14;
                        up9Var.y = list13;
                        up9Var.z = list15;
                        up9Var.A = list12;
                        up9Var.B = list16;
                        up9Var.C = list18;
                        up9Var.D = list19;
                        up9Var.G = 8;
                        sp9Var5.getClass();
                        String str1118 = (String) j27VarU1118.t;
                        list20 = list18;
                        jc3Var = jc3Var2;
                        objM6 = leg.M0(up9Var, new xh((Object) str1118, (Object) j27VarU1118, (Object) sp9Var5, ja3Var, (byte) 19), sp9Var5.a, true, false);
                        if (objM6 != jc3Var) {
                            return jc3Var;
                        }
                        gt5Var9 = gt5Var8;
                        list21 = list15;
                        list22 = list16;
                        list23 = list19;
                        objM8 = objM6;
                        list24 = list13;
                        list25 = list12;
                        list26 = list20;
                        list27 = (List) objM8;
                        j27 j27VarU1119 = U("mirror_notes", gt5Var9);
                        up9Var.v = null;
                        up9Var.w = null;
                        up9Var.x = list14;
                        up9Var.y = list24;
                        up9Var.z = list21;
                        up9Var.A = list25;
                        up9Var.B = list22;
                        up9Var.C = list26;
                        up9Var.D = list23;
                        up9Var.E = list27;
                        up9Var.G = 9;
                        sp9Var5.getClass();
                        String str1119 = (String) j27VarU1119.t;
                        list28 = list23;
                        objM7 = leg.M0(up9Var, new rp9(str1119, j27VarU1119, ja3Var, (byte) 2), sp9Var5.a, true, false);
                        if (objM7 == jc3Var) {
                            return jc3Var;
                        }
                        list29 = list27;
                        list30 = list14;
                        list31 = list24;
                        list32 = list28;
                        objM8 = objM7;
                        return new qr7(list30, list31, list21, list25, list22, list26, list32, list29, (List) objM8);
                    }
                }
                return jc3Var2;
            case 6:
                List list41 = up9Var.B;
                List list42 = up9Var.A;
                List list43 = up9Var.z;
                List list44 = up9Var.y;
                List list45 = up9Var.x;
                gt5 gt5Var18 = up9Var.w;
                sp9 sp9Var9 = up9Var.v;
                d26.N(objM8);
                list16 = list41;
                gt5Var6 = gt5Var18;
                list14 = list45;
                list13 = list44;
                list15 = list43;
                list12 = list42;
                sp9Var4 = sp9Var9;
                list17 = (List) objM8;
                j27 j27VarU11110 = U("mirror_favourites", gt5Var6);
                up9Var.v = sp9Var4;
                up9Var.w = gt5Var6;
                up9Var.x = list14;
                up9Var.y = list13;
                up9Var.z = list15;
                up9Var.A = list12;
                up9Var.B = list16;
                up9Var.C = list17;
                up9Var.G = 7;
                String str11110 = (String) j27VarU11110.t;
                gt5Var7 = gt5Var6;
                objM5 = leg.M0(up9Var, new rp9(str11110, j27VarU11110, ja3Var, b5), sp9Var4.a, true, false);
                if (objM5 != jc3Var2) {
                    objM8 = objM5;
                    list18 = list17;
                    gt5Var8 = gt5Var7;
                    sp9Var5 = sp9Var4;
                    list19 = (List) objM8;
                    j27 j27VarU11111 = U("mirror_hidden", gt5Var8);
                    up9Var.v = sp9Var5;
                    up9Var.w = gt5Var8;
                    up9Var.x = list14;
                    up9Var.y = list13;
                    up9Var.z = list15;
                    up9Var.A = list12;
                    up9Var.B = list16;
                    up9Var.C = list18;
                    up9Var.D = list19;
                    up9Var.G = 8;
                    sp9Var5.getClass();
                    String str11111 = (String) j27VarU11111.t;
                    list20 = list18;
                    jc3Var = jc3Var2;
                    objM6 = leg.M0(up9Var, new xh((Object) str11111, (Object) j27VarU11111, (Object) sp9Var5, ja3Var, (byte) 19), sp9Var5.a, true, false);
                    if (objM6 != jc3Var) {
                        return jc3Var;
                    }
                    gt5Var9 = gt5Var8;
                    list21 = list15;
                    list22 = list16;
                    list23 = list19;
                    objM8 = objM6;
                    list24 = list13;
                    list25 = list12;
                    list26 = list20;
                    list27 = (List) objM8;
                    j27 j27VarU11112 = U("mirror_notes", gt5Var9);
                    up9Var.v = null;
                    up9Var.w = null;
                    up9Var.x = list14;
                    up9Var.y = list24;
                    up9Var.z = list21;
                    up9Var.A = list25;
                    up9Var.B = list22;
                    up9Var.C = list26;
                    up9Var.D = list23;
                    up9Var.E = list27;
                    up9Var.G = 9;
                    sp9Var5.getClass();
                    String str11112 = (String) j27VarU11112.t;
                    list28 = list23;
                    objM7 = leg.M0(up9Var, new rp9(str11112, j27VarU11112, ja3Var, (byte) 2), sp9Var5.a, true, false);
                    if (objM7 == jc3Var) {
                        return jc3Var;
                    }
                    list29 = list27;
                    list30 = list14;
                    list31 = list24;
                    list32 = list28;
                    objM8 = objM7;
                    return new qr7(list30, list31, list21, list25, list22, list26, list32, list29, (List) objM8);
                }
                return jc3Var2;
            case 7:
                list18 = up9Var.C;
                list16 = up9Var.B;
                list12 = up9Var.A;
                list15 = up9Var.z;
                list13 = up9Var.y;
                list14 = up9Var.x;
                gt5 gt5Var19 = up9Var.w;
                sp9Var4 = up9Var.v;
                d26.N(objM8);
                gt5Var8 = gt5Var19;
                sp9Var5 = sp9Var4;
                list19 = (List) objM8;
                j27 j27VarU11113 = U("mirror_hidden", gt5Var8);
                up9Var.v = sp9Var5;
                up9Var.w = gt5Var8;
                up9Var.x = list14;
                up9Var.y = list13;
                up9Var.z = list15;
                up9Var.A = list12;
                up9Var.B = list16;
                up9Var.C = list18;
                up9Var.D = list19;
                up9Var.G = 8;
                sp9Var5.getClass();
                String str11113 = (String) j27VarU11113.t;
                list20 = list18;
                jc3Var = jc3Var2;
                objM6 = leg.M0(up9Var, new xh((Object) str11113, (Object) j27VarU11113, (Object) sp9Var5, ja3Var, (byte) 19), sp9Var5.a, true, false);
                if (objM6 != jc3Var) {
                    return jc3Var;
                }
                gt5Var9 = gt5Var8;
                list21 = list15;
                list22 = list16;
                list23 = list19;
                objM8 = objM6;
                list24 = list13;
                list25 = list12;
                list26 = list20;
                list27 = (List) objM8;
                j27 j27VarU11114 = U("mirror_notes", gt5Var9);
                up9Var.v = null;
                up9Var.w = null;
                up9Var.x = list14;
                up9Var.y = list24;
                up9Var.z = list21;
                up9Var.A = list25;
                up9Var.B = list22;
                up9Var.C = list26;
                up9Var.D = list23;
                up9Var.E = list27;
                up9Var.G = 9;
                sp9Var5.getClass();
                String str11114 = (String) j27VarU11114.t;
                list28 = list23;
                objM7 = leg.M0(up9Var, new rp9(str11114, j27VarU11114, ja3Var, (byte) 2), sp9Var5.a, true, false);
                if (objM7 == jc3Var) {
                    return jc3Var;
                }
                list29 = list27;
                list30 = list14;
                list31 = list24;
                list32 = list28;
                objM8 = objM7;
                return new qr7(list30, list31, list21, list25, list22, list26, list32, list29, (List) objM8);
            case 8:
                List list46 = up9Var.D;
                List list47 = up9Var.C;
                List list48 = up9Var.B;
                List list49 = up9Var.A;
                List list50 = up9Var.z;
                List list51 = up9Var.y;
                List list52 = up9Var.x;
                gt5Var9 = up9Var.w;
                sp9Var5 = up9Var.v;
                d26.N(objM8);
                list21 = list50;
                list24 = list51;
                list14 = list52;
                list25 = list49;
                list22 = list48;
                list26 = list47;
                list23 = list46;
                jc3Var = jc3Var2;
                list27 = (List) objM8;
                j27 j27VarU11115 = U("mirror_notes", gt5Var9);
                up9Var.v = null;
                up9Var.w = null;
                up9Var.x = list14;
                up9Var.y = list24;
                up9Var.z = list21;
                up9Var.A = list25;
                up9Var.B = list22;
                up9Var.C = list26;
                up9Var.D = list23;
                up9Var.E = list27;
                up9Var.G = 9;
                sp9Var5.getClass();
                String str11115 = (String) j27VarU11115.t;
                list28 = list23;
                objM7 = leg.M0(up9Var, new rp9(str11115, j27VarU11115, ja3Var, (byte) 2), sp9Var5.a, true, false);
                if (objM7 == jc3Var) {
                    return jc3Var;
                }
                list29 = list27;
                list30 = list14;
                list31 = list24;
                list32 = list28;
                objM8 = objM7;
                return new qr7(list30, list31, list21, list25, list22, list26, list32, list29, (List) objM8);
            case 9:
                List list53 = up9Var.E;
                List list54 = up9Var.D;
                list26 = up9Var.C;
                list22 = up9Var.B;
                list25 = up9Var.A;
                list21 = up9Var.z;
                List list55 = up9Var.y;
                List list56 = up9Var.x;
                d26.N(objM8);
                list29 = list53;
                list32 = list54;
                list30 = list56;
                list31 = list55;
                return new qr7(list30, list31, list21, list25, list22, list26, list32, list29, (List) objM8);
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (defpackage.cyf.b(r6, r7, null, null, r12, 14) == r5) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object z(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.y
            com.cinopsys.movieshows.MainActivity r0 = (com.cinopsys.movieshows.MainActivity) r0
            byte r1 = r12.x
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L15
            defpackage.d26.N(r13)
            goto L58
        L15:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r12)
            return r2
        L1b:
            defpackage.d26.N(r13)
            goto L32
        L1f:
            defpackage.d26.N(r13)
            ew0 r13 = r0.t()
            java.lang.Object r1 = r12.z
            wv0 r1 = (defpackage.wv0) r1
            r12.x = r4
            java.lang.Object r13 = r13.g(r1, r12)
            if (r13 == r5) goto L57
        L32:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L40
            f4b r12 = r0.E0
            r12.setValue(r2)
            goto L58
        L40:
            java.lang.Object r13 = r12.A
            r6 = r13
            cyf r6 = (defpackage.cyf) r6
            java.lang.Object r13 = r12.B
            r7 = r13
            java.lang.String r7 = (java.lang.String) r7
            r12.x = r3
            r8 = 0
            r9 = 0
            r11 = 14
            r10 = r12
            java.lang.Object r12 = defpackage.cyf.b(r6, r7, r8, r9, r10, r11)
            if (r12 != r5) goto L58
        L57:
            return r5
        L58:
            woi r12 = defpackage.woi.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.z(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((ii) v((ja3) obj2, (sfi) obj)).x(woiVar);
            case 5:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((ii) v((ja3) obj2, (pfi) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 15:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 18:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 19:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 20:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 22:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 23:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 24:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 25:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 26:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 27:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 28:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((ii) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        switch (b) {
            case 0:
                return new ii((uoe) this.y, (li) this.z, (List) this.A, (za8) obj2, ja3Var, (byte) 0);
            case 1:
                return new ii((b41) this.y, (String) this.z, (Uri) this.A, (m12) obj2, ja3Var, (byte) 1);
            case 2:
                return new ii((cv2) this.y, (nu2) this.z, (String) this.A, (euh) obj2, ja3Var, (byte) 2);
            case 3:
                return new ii((byte) 3, ja3Var, (nj3) this.A, (fj3) obj2);
            case 4:
                ii iiVar = new ii(ja3Var, (gt5) obj2, (tgd) this.A);
                iiVar.z = obj;
                return iiVar;
            case 5:
                return new ii((byte) 5, ja3Var, (q8e) this.A, (gt5) obj2);
            case 6:
                ii iiVar2 = new ii(obj2, ja3Var, (byte) 6);
                iiVar2.z = obj;
                return iiVar2;
            case 7:
                ii iiVar3 = new ii(obj2, ja3Var, (byte) 7);
                iiVar3.A = obj;
                return iiVar3;
            case 8:
                return new ii((d18) this.y, (d28) this.z, (String) this.A, (e28) obj2, ja3Var, (byte) 8);
            case 9:
                return new ii((MainActivity) this.y, (wv0) this.z, (cyf) this.A, (String) obj2, ja3Var, (byte) 9);
            case 10:
                ii iiVar4 = new ii(obj2, ja3Var, (byte) 10);
                iiVar4.A = obj;
                return iiVar4;
            case 11:
                return new ii((ym9) this.y, (ap9) this.z, (cmh) this.A, (cn9) obj2, ja3Var, (byte) 11);
            case 12:
                ii iiVar5 = new ii(obj2, ja3Var, (byte) 12);
                iiVar5.A = obj;
                return iiVar5;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new ii((l0a) this.y, (String) this.z, (nv9) this.A, (gt5) obj2, ja3Var, (byte) 13);
            case 14:
                ii iiVar6 = new ii((l0a) this.z, (String) this.A, (nv9) obj2, ja3Var, (byte) 14);
                iiVar6.y = obj;
                return iiVar6;
            case 15:
                ii iiVar7 = new ii((bea) this.z, (ega) this.A, (String) obj2, ja3Var, (byte) 15);
                iiVar7.y = obj;
                return iiVar7;
            case 16:
                return new ii((qza) this.z, (Bitmap) this.A, (bu0) obj2, ja3Var, (byte) 16);
            case 17:
                return new ii((byte) 17, ja3Var, (qza) this.A, (qub) obj2);
            case 18:
                return new ii((qza) this.y, (String) this.z, (String) this.A, (String) obj2, ja3Var, (byte) 18);
            case 19:
                ii iiVar8 = new ii((bea) this.z, (qza) this.A, (String) obj2, ja3Var, (byte) 19);
                iiVar8.y = obj;
                return iiVar8;
            case 20:
                ii iiVar9 = new ii((byte) 20, ja3Var, (igb) this.A, (String) obj2);
                iiVar9.z = obj;
                return iiVar9;
            case 21:
                return new ii((bgb) this.y, (igb) this.z, (String) this.A, (teb) obj2, ja3Var, (byte) 21);
            case 22:
                return new ii((qnc) this.z, (snc) this.A, (e4a) obj2, ja3Var, (byte) 22);
            case 23:
                return new ii((x4d) this.y, (Map) this.z, (lbc) this.A, (fv9) obj2, ja3Var, (byte) 23);
            case 24:
                ii iiVar10 = new ii(obj2, ja3Var, (byte) 24);
                iiVar10.A = obj;
                return iiVar10;
            case 25:
                return new ii((byte) 25, ja3Var, (z3e) this.A, (mui) obj2);
            case 26:
                return new ii((jhh) this.y, (String) this.z, (Integer) this.A, (String) obj2, ja3Var, (byte) 26);
            case 27:
                ii iiVar11 = new ii(obj2, ja3Var, (byte) 27);
                iiVar11.A = obj;
                return iiVar11;
            case 28:
                ii iiVar12 = new ii((ubj) this.z, (String) this.A, (String) obj2, ja3Var, (byte) 28);
                iiVar12.y = obj;
                return iiVar12;
            default:
                return new ii((o78) this.y, (bdk) this.z, (ack) this.A, (Context) obj2, ja3Var, (byte) 29);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:115:0x0203  */
    /* JADX WARN: Code duplicated, block: B:117:0x0211  */
    /* JADX WARN: Code duplicated, block: B:122:0x021f  */
    /* JADX WARN: Code duplicated, block: B:124:0x022f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0243 A[Catch: CancellationException -> 0x0269, PHI: r4
      0x0243: PHI (r4v69 o1d) = (r4v75 o1d), (r4v89 o1d) binds: [B:126:0x0241, B:106:0x01d5] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x0269, blocks: (B:103:0x01cd, B:125:0x0230, B:127:0x0243, B:129:0x0249, B:132:0x0258, B:134:0x025c, B:106:0x01d5), top: B:457:0x01bd }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0258 A[Catch: CancellationException -> 0x0269, TryCatch #2 {CancellationException -> 0x0269, blocks: (B:103:0x01cd, B:125:0x0230, B:127:0x0243, B:129:0x0249, B:132:0x0258, B:134:0x025c, B:106:0x01d5), top: B:457:0x01bd }] */
    /* JADX WARN: Code duplicated, block: B:134:0x025c A[Catch: CancellationException -> 0x0269, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0269, blocks: (B:103:0x01cd, B:125:0x0230, B:127:0x0243, B:129:0x0249, B:132:0x0258, B:134:0x025c, B:106:0x01d5), top: B:457:0x01bd }] */
    /* JADX WARN: Code duplicated, block: B:213:0x04bc A[PHI: r1 r4
      0x04bc: PHI (r1v41 qfi) = (r1v40 qfi), (r1v40 qfi), (r1v51 qfi) binds: [B:210:0x04aa, B:212:0x04ba, B:204:0x0470] A[DONT_GENERATE, DONT_INLINE]
      0x04bc: PHI (r4v59 sfi) = (r4v58 sfi), (r4v58 sfi), (r4v64 sfi) binds: [B:210:0x04aa, B:212:0x04ba, B:204:0x0470] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:215:0x04d2 A[PHI: r1 r3
      0x04d2: PHI (r1v43 sfi) = (r1v42 sfi), (r1v53 sfi) binds: [B:214:0x04d0, B:203:0x0466] A[DONT_GENERATE, DONT_INLINE]
      0x04d2: PHI (r3v28 java.lang.Object) = (r3v26 java.lang.Object), (r3v30 java.lang.Object) binds: [B:214:0x04d0, B:203:0x0466] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:248:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:254:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:293:0x0741  */
    /* JADX WARN: Code duplicated, block: B:295:0x0745  */
    /* JADX WARN: Code duplicated, block: B:296:0x0750  */
    /* JADX WARN: Code duplicated, block: B:298:0x0754  */
    /* JADX WARN: Code duplicated, block: B:299:0x075f  */
    /* JADX WARN: Code duplicated, block: B:303:0x0776  */
    /* JADX WARN: Code duplicated, block: B:304:0x0792  */
    /* JADX WARN: Code duplicated, block: B:306:0x0796  */
    /* JADX WARN: Code duplicated, block: B:308:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:312:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:314:0x07da  */
    /* JADX WARN: Code duplicated, block: B:318:0x0802  */
    /* JADX WARN: Code duplicated, block: B:320:0x0808  */
    /* JADX WARN: Code duplicated, block: B:323:0x081b  */
    /* JADX WARN: Code duplicated, block: B:325:0x082e  */
    /* JADX WARN: Code duplicated, block: B:330:0x0842  */
    /* JADX WARN: Code duplicated, block: B:332:0x0856  */
    /* JADX WARN: Code duplicated, block: B:334:0x0873  */
    /* JADX WARN: Code duplicated, block: B:336:0x0877  */
    /* JADX WARN: Code duplicated, block: B:339:0x088f  */
    /* JADX WARN: Code duplicated, block: B:341:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:343:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:346:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:351:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:353:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:356:0x0906 A[LOOP:9: B:344:0x08b1->B:356:0x0906, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:359:0x0916 A[PHI: r7
      0x0916: PHI (r7v13 woi) = (r7v12 woi), (r7v14 woi) binds: [B:335:0x0875, B:480:0x0916] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:362:0x091d  */
    /* JADX WARN: Code duplicated, block: B:363:0x092e  */
    /* JADX WARN: Code duplicated, block: B:365:0x0932  */
    /* JADX WARN: Code duplicated, block: B:366:0x0935  */
    /* JADX WARN: Code duplicated, block: B:368:0x0938  */
    /* JADX WARN: Code duplicated, block: B:369:0x0944  */
    /* JADX WARN: Code duplicated, block: B:372:0x09a5 A[LOOP:7: B:301:0x0763->B:372:0x09a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:374:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:375:0x09b7  */
    /* JADX WARN: Code duplicated, block: B:377:0x09bd A[LOOP:13: B:377:0x09bd->B:494:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:380:0x0a32  */
    /* JADX WARN: Code duplicated, block: B:428:0x0b13  */
    /* JADX WARN: Code duplicated, block: B:431:0x0b24  */
    /* JADX WARN: Code duplicated, block: B:433:0x0b2a  */
    /* JADX WARN: Code duplicated, block: B:434:0x0b2d  */
    /* JADX WARN: Code duplicated, block: B:436:0x0b30  */
    /* JADX WARN: Code duplicated, block: B:438:0x0b34  */
    /* JADX WARN: Code duplicated, block: B:439:0x0b37  */
    /* JADX WARN: Code duplicated, block: B:445:0x0b62  */
    /* JADX WARN: Code duplicated, block: B:447:0x0b66  */
    /* JADX WARN: Code duplicated, block: B:451:0x0b87  */
    /* JADX WARN: Code duplicated, block: B:470:0x05ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:477:0x09ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:478:0x0a2f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:480:0x0916 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:481:0x08c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:483:0x0909 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:486:0x08f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:0x07f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x0835 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:526:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v156 */
    /* JADX WARN: Type inference failed for: r0v76 */
    /* JADX WARN: Type inference failed for: r0v77, types: [gt5] */
    /* JADX WARN: Type inference failed for: r12v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v56, types: [p8e] */
    /* JADX WARN: Type inference failed for: r1v61, types: [p8e] */
    /* JADX WARN: Type inference failed for: r1v76 */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3, types: [tdb] */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.Map, tdb] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r8v33, types: [java.lang.Object[], yth[]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x021d -> B:111:0x01f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x0255 -> B:111:0x01f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:133:0x025a -> B:111:0x01f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:135:0x0266 -> B:111:0x01f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:138:0x0276 -> B:111:0x01f4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r67) {
        /*
            Method dump skipped, instruction units count: 3038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii(ja3 ja3Var, gt5 gt5Var, tgd tgdVar) {
        super(2, ja3Var);
        this.w = (byte) 4;
        this.A = tgdVar;
        this.B = gt5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ii(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ii(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.B = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ii(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
    }
}
