package com.cinopsys.movieshows.data.worker;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.cinopsys.movieshows.MainActivity;
import com.cinopsys.movieshows.R;
import defpackage.aha;
import defpackage.bf3;
import defpackage.bki;
import defpackage.bzc;
import defpackage.d26;
import defpackage.ds;
import defpackage.ef8;
import defpackage.fha;
import defpackage.fhb;
import defpackage.h6e;
import defpackage.hga;
import defpackage.hv6;
import defpackage.jc3;
import defpackage.jga;
import defpackage.jha;
import defpackage.jk3;
import defpackage.jv1;
import defpackage.k3b;
import defpackage.kv6;
import defpackage.l0f;
import defpackage.la3;
import defpackage.leg;
import defpackage.lfg;
import defpackage.lga;
import defpackage.lk3;
import defpackage.ms0;
import defpackage.n0a;
import defpackage.nsf;
import defpackage.o37;
import defpackage.oga;
import defpackage.oha;
import defpackage.ov6;
import defpackage.pga;
import defpackage.pv6;
import defpackage.qgl;
import defpackage.qk3;
import defpackage.qp3;
import defpackage.qt6;
import defpackage.rk3;
import defpackage.rl2;
import defpackage.rv3;
import defpackage.sja;
import defpackage.t2d;
import defpackage.uga;
import defpackage.uk4;
import defpackage.ul8;
import defpackage.v4a;
import defpackage.wh9;
import defpackage.woi;
import defpackage.wv0;
import defpackage.xw2;
import defpackage.yga;
import defpackage.yk4;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class NotificationCheckWorker extends CoroutineWorker {
    public static final ef8 p = new ef8("NotificationCheckWorker");
    public static final v4a q = new v4a();
    public static final long r;
    public final wv0 g;
    public final jga h;
    public final jha i;
    public final l0f j;
    public final jk3 k;
    public final fha l;
    public final ms0 m;
    public final fhb n;
    public boolean o;

    static {
        xw2 xw2Var = uk4.t;
        r = uk4.d(bki.d0(3, yk4.HOURS));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationCheckWorker(wv0 wv0Var, Context context, WorkerParameters workerParameters, jga jgaVar, jha jhaVar, l0f l0fVar, jk3 jk3Var, fha fhaVar, ms0 ms0Var, fhb fhbVar) {
        super(context, workerParameters);
        wv0Var.getClass();
        context.getClass();
        workerParameters.getClass();
        jgaVar.getClass();
        jhaVar.getClass();
        l0fVar.getClass();
        jk3Var.getClass();
        fhaVar.getClass();
        ms0Var.getClass();
        fhbVar.getClass();
        this.g = wv0Var;
        this.h = jgaVar;
        this.i = jhaVar;
        this.j = l0fVar;
        this.k = jk3Var;
        this.l = fhaVar;
        this.m = ms0Var;
        this.n = fhbVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
    
        if (r1 != r7) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [ja3, la3, nga] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v3, types: [t4a] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [t4a] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v3, types: [v4a] */
    /* JADX WARN: Type inference failed for: r10v4, types: [v4a] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r1v10, types: [v4a] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [v4a] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.cinopsys.movieshows.data.worker.NotificationCheckWorker, o78] */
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
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.ja3 r10) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.nga
            if (r0 == 0) goto L13
            r0 = r10
            nga r0 = (defpackage.nga) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L1a
        L13:
            nga r0 = new nga
            la3 r10 = (defpackage.la3) r10
            r0.<init>(r9, r10)
        L1a:
            java.lang.Object r10 = r0.x
            int r1 = r0.z
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            jc3 r7 = defpackage.jc3.q
            if (r1 == 0) goto L51
            if (r1 == r5) goto L4a
            if (r1 == r4) goto L44
            if (r1 == r3) goto L3e
            if (r1 != r2) goto L38
            java.lang.Object r9 = r0.w
            v4a r0 = r0.v
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> La4
            goto L9b
        L38:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r6
        L3e:
            v4a r1 = r0.v
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> La6
            goto L89
        L44:
            v4a r0 = r0.v
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> La4
            goto L77
        L4a:
            v4a r1 = r0.v
            defpackage.d26.N(r10)
            r10 = r1
            goto L60
        L51:
            defpackage.d26.N(r10)
            v4a r10 = com.cinopsys.movieshows.data.worker.NotificationCheckWorker.q
            r0.v = r10
            r0.z = r5
            java.lang.Object r1 = r10.c(r0)
            if (r1 == r7) goto L98
        L60:
            androidx.work.WorkerParameters r1 = r9.b     // Catch: java.lang.Throwable -> La9
            ln3 r1 = r1.b     // Catch: java.lang.Throwable -> La9
            java.lang.String r5 = "rearm_only"
            boolean r1 = r1.a(r5)     // Catch: java.lang.Throwable -> La9
            if (r1 == 0) goto L7c
            r0.v = r10     // Catch: java.lang.Throwable -> La9
            r0.z = r4     // Catch: java.lang.Throwable -> La9
            java.lang.Object r9 = r9.l(r0)     // Catch: java.lang.Throwable -> La9
            if (r9 == r7) goto L98
            r0 = r10
        L77:
            m78 r9 = defpackage.n78.a()     // Catch: java.lang.Throwable -> La4
            goto L9d
        L7c:
            r0.v = r10     // Catch: java.lang.Throwable -> La9
            r0.z = r3     // Catch: java.lang.Throwable -> La9
            java.lang.Object r1 = r9.g(r0)     // Catch: java.lang.Throwable -> La9
            if (r1 == r7) goto L98
            r8 = r1
            r1 = r10
            r10 = r8
        L89:
            r3 = r10
            n78 r3 = (defpackage.n78) r3     // Catch: java.lang.Throwable -> La6
            r0.v = r1     // Catch: java.lang.Throwable -> La6
            r0.w = r10     // Catch: java.lang.Throwable -> La6
            r0.z = r2     // Catch: java.lang.Throwable -> La6
            java.lang.Object r9 = r9.l(r0)     // Catch: java.lang.Throwable -> La6
            if (r9 != r7) goto L99
        L98:
            return r7
        L99:
            r9 = r10
            r0 = r1
        L9b:
            n78 r9 = (defpackage.n78) r9     // Catch: java.lang.Throwable -> La4
        L9d:
            r0.g(r6)
            r9.getClass()
            return r9
        La4:
            r9 = move-exception
            goto Lab
        La6:
            r9 = move-exception
            r0 = r1
            goto Lab
        La9:
            r9 = move-exception
            r0 = r10
        Lab:
            r0.g(r6)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cinopsys.movieshows.data.worker.NotificationCheckWorker.c(ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x010c, code lost:
    
        if (m(r5, r12, r4, r14, r6) == r11) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cinopsys.movieshows.data.worker.NotificationCheckWorker.g(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object h(String str, la3 la3Var) {
        oga ogaVar;
        qt6 qt6Var;
        Context context = this.a;
        if (la3Var instanceof oga) {
            ogaVar = (oga) la3Var;
            int i = ogaVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                ogaVar.y = i - Integer.MIN_VALUE;
            } else {
                ogaVar = new oga(this, la3Var);
            }
        } else {
            ogaVar = new oga(this, la3Var);
        }
        Object objB = ogaVar.w;
        int i2 = ogaVar.y;
        try {
            if (i2 == 0) {
                d26.N(objB);
                hv6 hv6Var = new hv6(context);
                hv6Var.c = str;
                ov6.a(hv6Var);
                kv6 kv6VarA = hv6Var.a();
                bzc bzcVarA = nsf.a(context);
                ogaVar.v = str;
                ogaVar.y = 1;
                objB = bzcVarA.b(kv6VarA, ogaVar);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = ogaVar.v;
                d26.N(objB);
            }
            pv6 pv6Var = (pv6) objB;
            lfg lfgVar = pv6Var instanceof lfg ? (lfg) pv6Var : null;
            if (lfgVar == null || (qt6Var = lfgVar.a) == null) {
                return null;
            }
            return qgl.n0(qt6Var);
        } catch (Exception e) {
            ef8 ef8Var = p;
            ef8Var.getClass();
            leg.X0(ef8Var.a, e, "Failed to load bitmap from " + str, true);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:46:0x0113  */
    /* JADX WARN: Code duplicated, block: B:51:0x014b A[LOOP:4: B:50:0x0149->B:51:0x014b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(o37 o37Var, la3 la3Var) {
        pga pgaVar;
        o37 o37Var2;
        sja sjaVar;
        Set set;
        Object objA;
        o37 o37Var3;
        Set set2;
        Set setC;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i;
        int i2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int size2;
        int i3;
        ArrayList arrayList5;
        int size3;
        Object obj;
        jv1 jv1Var;
        String str;
        if (la3Var instanceof pga) {
            pgaVar = (pga) la3Var;
            int i4 = pgaVar.A;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                pgaVar.A = i4 - Integer.MIN_VALUE;
            } else {
                pgaVar = new pga(this, la3Var);
            }
        } else {
            pgaVar = new pga(this, la3Var);
        }
        Object objV = pgaVar.y;
        int i5 = pgaVar.A;
        jga jgaVar = this.h;
        jc3 jc3Var = jc3.q;
        if (i5 == 0) {
            d26.N(objV);
            pgaVar.v = o37Var;
            pgaVar.A = 1;
            objV = bf3.v(jgaVar.d.e, pgaVar);
            if (objV != jc3Var) {
            }
            return jc3Var;
        }
        if (i5 == 1) {
            o37Var = pgaVar.v;
            d26.N(objV);
        } else {
            if (i5 == 2) {
                sja sjaVar2 = pgaVar.w;
                o37 o37Var4 = pgaVar.v;
                d26.N(objV);
                sjaVar = sjaVar2;
                o37Var2 = o37Var4;
                set = (Set) objV;
                pgaVar.v = o37Var2;
                pgaVar.w = sjaVar;
                pgaVar.x = set;
                pgaVar.A = 3;
                objA = jgaVar.a(o37Var2, sjaVar, 1000, pgaVar);
                if (objA != jc3Var) {
                    o37Var3 = o37Var2;
                    set2 = set;
                    objV = objA;
                }
                return jc3Var;
            }
            if (i5 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            set2 = pgaVar.x;
            sjaVar = pgaVar.w;
            o37Var3 = pgaVar.v;
            d26.N(objV);
        }
        hga hgaVar = (hga) objV;
        List listA = hgaVar.a();
        List listB = hgaVar.b();
        setC = hgaVar.c();
        arrayList = new ArrayList();
        for (Object obj2 : listA) {
            if (!set2.contains(h6e.s0(((n0a) obj2).b).e())) {
                arrayList.add(obj2);
            }
        }
        arrayList2 = new ArrayList();
        size = arrayList.size();
        i = 0;
        i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            str = ((n0a) obj3).q;
            if (str != null) {
                arrayList2.add(str);
            }
        }
        arrayList3 = new ArrayList();
        for (Object obj4 : listB) {
            if (!setC.contains(((jv1) obj4).d())) {
                arrayList3.add(obj4);
            }
        }
        arrayList4 = new ArrayList();
        size2 = arrayList3.size();
        i3 = 0;
        while (i3 < size2) {
            obj = arrayList3.get(i3);
            i3++;
            jv1Var = (jv1) obj;
            if (!set2.contains(h6e.c0(jv1Var.c(), jv1Var.a(), jv1Var.d()).e())) {
                arrayList4.add(obj);
            }
        }
        arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
        size3 = arrayList4.size();
        while (i < size3) {
            Object obj5 = arrayList4.get(i);
            i++;
            arrayList5.add(((jv1) obj5).b());
        }
        return t2d.f(o37Var3, sjaVar, arrayList2, arrayList5);
        sja sjaVar3 = (sja) objV;
        pgaVar.v = o37Var;
        pgaVar.w = sjaVar3;
        pgaVar.A = 2;
        Object objC = this.i.c(pgaVar);
        if (objC != jc3Var) {
            objV = objC;
            o37Var2 = o37Var;
            sjaVar = sjaVar3;
            set = (Set) objV;
            pgaVar.v = o37Var2;
            pgaVar.w = sjaVar;
            pgaVar.x = set;
            pgaVar.A = 3;
            objA = jgaVar.a(o37Var2, sjaVar, 1000, pgaVar);
            if (objA != jc3Var) {
                o37Var3 = o37Var2;
                set2 = set;
                objV = objA;
                hga hgaVar2 = (hga) objV;
                List listA2 = hgaVar2.a();
                List listB2 = hgaVar2.b();
                setC = hgaVar2.c();
                arrayList = new ArrayList();
                while (r1.hasNext()) {
                    if (!set2.contains(h6e.s0(((n0a) obj2).b).e())) {
                        arrayList.add(obj2);
                    }
                }
                arrayList2 = new ArrayList();
                size = arrayList.size();
                i = 0;
                i2 = 0;
                while (i2 < size) {
                    Object obj6 = arrayList.get(i2);
                    i2++;
                    str = ((n0a) obj6).q;
                    if (str != null) {
                        arrayList2.add(str);
                    }
                }
                arrayList3 = new ArrayList();
                while (r2.hasNext()) {
                    if (!setC.contains(((jv1) obj4).d())) {
                        arrayList3.add(obj4);
                    }
                }
                arrayList4 = new ArrayList();
                size2 = arrayList3.size();
                i3 = 0;
                while (i3 < size2) {
                    obj = arrayList3.get(i3);
                    i3++;
                    jv1Var = (jv1) obj;
                    if (!set2.contains(h6e.c0(jv1Var.c(), jv1Var.a(), jv1Var.d()).e())) {
                        arrayList4.add(obj);
                    }
                }
                arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                size3 = arrayList4.size();
                while (i < size3) {
                    Object obj7 = arrayList4.get(i);
                    i++;
                    arrayList5.add(((jv1) obj7).b());
                }
                return t2d.f(o37Var3, sjaVar, arrayList2, arrayList5);
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        if (n(r2, r10, r4, r5, r6) == r7) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.s2d r10, defpackage.kga r11, defpackage.la3 r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.qga
            if (r0 == 0) goto L14
            r0 = r12
            qga r0 = (defpackage.qga) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.z = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            qga r0 = new qga
            r0.<init>(r9, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.x
            int r0 = r6.z
            r1 = 2
            r2 = 1
            r3 = 0
            jc3 r7 = defpackage.jc3.q
            if (r0 == 0) goto L3e
            if (r0 == r2) goto L33
            if (r0 != r1) goto L2d
            defpackage.d26.N(r12)
            goto L7c
        L2d:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r3
        L33:
            kga r10 = r6.w
            s2d r11 = r6.v
            defpackage.d26.N(r12)
            r8 = r11
            r11 = r10
            r10 = r8
            goto L5b
        L3e:
            defpackage.d26.N(r12)
            n0a r12 = r10.c()
            if (r12 == 0) goto L5b
            sja r0 = r11.e()
            android.content.Context r4 = r11.a()
            r6.v = r10
            r6.w = r11
            r6.z = r2
            java.lang.Object r12 = r9.o(r12, r0, r4, r6)
            if (r12 == r7) goto L7b
        L5b:
            jv1 r2 = r10.a()
            if (r2 == 0) goto L7c
            java.lang.String r10 = r10.d()
            sja r4 = r11.e()
            android.content.Context r5 = r11.a()
            r6.v = r3
            r6.w = r3
            r6.z = r1
            r1 = r9
            r3 = r10
            java.lang.Object r9 = r1.n(r2, r3, r4, r5, r6)
            if (r9 != r7) goto L7c
        L7b:
            return r7
        L7c:
            woi r9 = defpackage.woi.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cinopsys.movieshows.data.worker.NotificationCheckWorker.j(s2d, kga, la3):java.lang.Object");
    }

    public final void k(int i, Intent intent, String str, String str2, o37 o37Var, lga lgaVar) {
        ef8 ef8Var = p;
        Context context = this.a;
        PendingIntent activity = PendingIntent.getActivity(context, i, intent, 201326592);
        aha ahaVar = new aha(context, "upcoming_releases_channel");
        Notification notification = ahaVar.u;
        notification.icon = R.drawable.ic_notification;
        ahaVar.e = aha.b(str);
        ahaVar.f = aha.b(str2);
        ahaVar.i = 0;
        ahaVar.g = activity;
        ahaVar.c(16);
        if (o37Var != null) {
            notification.when = o37Var.e();
            ahaVar.j = true;
        }
        Bitmap bitmapB = lgaVar.b();
        if (bitmapB != null) {
            ahaVar.d(bitmapB);
        }
        Bitmap bitmapA = lgaVar.a();
        if (bitmapA != null) {
            yga ygaVar = new yga();
            ygaVar.d(bitmapA);
            ygaVar.c(lgaVar.b());
            ahaVar.e(ygaVar);
        }
        try {
            oha.b(context).c(i, ahaVar.a());
            ef8Var.getClass();
        } catch (SecurityException e) {
            ef8Var.getClass();
            leg.g0(ef8Var.a, "No permission to show notification", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        if (r8 == r6) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(defpackage.la3 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.rga
            if (r0 == 0) goto L13
            r0 = r8
            rga r0 = (defpackage.rga) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            rga r0 = new rga
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.v
            int r1 = r0.x
            r2 = 0
            android.content.Context r3 = r7.a
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r5) goto L33
            if (r1 != r4) goto L2d
            defpackage.d26.N(r8)     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            goto L85
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r2
        L33:
            defpackage.d26.N(r8)     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            goto L48
        L37:
            defpackage.d26.N(r8)
            jga r8 = r7.h     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            r0.x = r5     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            csb r8 = r8.d     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            xrb r8 = r8.d     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            java.lang.Object r8 = defpackage.bf3.v(r8, r0)     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            if (r8 == r6) goto L84
        L48:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            if (r8 == 0) goto L60
            int r8 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            r1 = 33
            if (r8 < r1) goto L5e
            java.lang.String r8 = "android.permission.POST_NOTIFICATIONS"
            int r8 = defpackage.es.b(r3, r8)     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            if (r8 != 0) goto L60
        L5e:
            r8 = r5
            goto L61
        L60:
            r8 = 0
        L61:
            gu3 r1 = defpackage.gu3.a     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            ii2 r1 = defpackage.q37.a     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            o37 r1 = r1.e()     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            if (r8 == 0) goto L88
            boolean r8 = r7.o     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            if (r8 == 0) goto L7c
            xw2 r7 = defpackage.uk4.t     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            yk4 r7 = defpackage.yk4.MINUTES     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            long r7 = defpackage.bki.d0(r5, r7)     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            o37 r2 = r1.d(r7)     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            goto L88
        L7c:
            r0.x = r4     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            java.lang.Object r8 = r7.i(r1, r0)     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            if (r8 != r6) goto L85
        L84:
            return r6
        L85:
            r2 = r8
            o37 r2 = (defpackage.o37) r2     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
        L88:
            defpackage.ad4.h(r3, r2)     // Catch: java.lang.Exception -> L8c java.util.concurrent.CancellationException -> L9c
            goto L99
        L8c:
            r7 = move-exception
            ef8 r8 = com.cinopsys.movieshows.data.worker.NotificationCheckWorker.p
            r8.getClass()
            java.lang.String r8 = r8.a
            java.lang.String r0 = "Failed to re-arm notification alarm"
            defpackage.leg.X0(r8, r7, r0, r5)
        L99:
            woi r7 = defpackage.woi.a
            return r7
        L9c:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cinopsys.movieshows.data.worker.NotificationCheckWorker.l(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x022e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0232  */
    /* JADX WARN: Code duplicated, block: B:48:0x0236  */
    /* JADX WARN: Code duplicated, block: B:51:0x0240  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0240 -> B:52:0x024c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0272 -> B:56:0x0273). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(defpackage.sja r25, defpackage.o37 r26, boolean r27, android.content.Context r28, defpackage.la3 r29) {
        /*
            Method dump skipped, instruction units count: 900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cinopsys.movieshows.data.worker.NotificationCheckWorker.m(sja, o37, boolean, android.content.Context, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:56:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c1 A[PHI: r1 r3 r5 r6 r8 r9 r12
      0x01c1: PHI (r1v11 java.lang.String) = (r1v8 java.lang.String), (r1v12 java.lang.String) binds: [B:60:0x01c5, B:57:0x01bf] A[DONT_GENERATE, DONT_INLINE]
      0x01c1: PHI (r3v15 java.lang.String) = (r3v10 java.lang.String), (r3v16 java.lang.String) binds: [B:60:0x01c5, B:57:0x01bf] A[DONT_GENERATE, DONT_INLINE]
      0x01c1: PHI (r5v29 java.lang.String) = (r5v25 java.lang.String), (r5v30 java.lang.String) binds: [B:60:0x01c5, B:57:0x01bf] A[DONT_GENERATE, DONT_INLINE]
      0x01c1: PHI (r6v13 o37) = (r6v9 o37), (r6v14 o37) binds: [B:60:0x01c5, B:57:0x01bf] A[DONT_GENERATE, DONT_INLINE]
      0x01c1: PHI (r8v11 java.lang.String) = (r8v8 java.lang.String), (r8v12 java.lang.String) binds: [B:60:0x01c5, B:57:0x01bf] A[DONT_GENERATE, DONT_INLINE]
      0x01c1: PHI (r9v5 jv1) = (r9v3 jv1), (r9v6 jv1) binds: [B:60:0x01c5, B:57:0x01bf] A[DONT_GENERATE, DONT_INLINE]
      0x01c1: PHI (r12v5 java.lang.Object) = (r12v3 java.lang.Object), (r12v6 java.lang.Object) binds: [B:60:0x01c5, B:57:0x01bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:74:0x021a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0231  */
    /* JADX WARN: Code duplicated, block: B:80:0x0250  */
    /* JADX WARN: Code duplicated, block: B:81:0x0253  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x020e, code lost:
    
        if (r2 == r12) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(defpackage.jv1 r26, java.lang.String r27, defpackage.sja r28, android.content.Context r29, defpackage.la3 r30) {
        /*
            Method dump skipped, instruction units count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cinopsys.movieshows.data.worker.NotificationCheckWorker.n(jv1, java.lang.String, sja, android.content.Context, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x017b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0187  */
    /* JADX WARN: Code duplicated, block: B:52:0x018a  */
    /* JADX WARN: Code duplicated, block: B:54:0x018d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0199  */
    /* JADX WARN: Code duplicated, block: B:60:0x019c  */
    /* JADX WARN: Code duplicated, block: B:62:0x019f  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01de  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object o(n0a n0aVar, sja sjaVar, Context context, la3 la3Var) {
        uga ugaVar;
        o37 o37VarD;
        String quantityString;
        n0a n0aVar2;
        String str;
        String str2;
        String str3;
        String str4;
        o37 o37Var;
        rk3 rk3Var;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        o37 o37Var2;
        Bitmap bitmap;
        n0a n0aVar3;
        String strA;
        String strB;
        o37 o37Var3;
        String str10;
        Bitmap bitmap2;
        String str11;
        n0a n0aVar4;
        if (la3Var instanceof uga) {
            ugaVar = (uga) la3Var;
            int i = ugaVar.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                ugaVar.F = i - Integer.MIN_VALUE;
            } else {
                ugaVar = new uga(this, la3Var);
            }
        } else {
            ugaVar = new uga(this, la3Var);
        }
        Object objH = ugaVar.D;
        int i2 = ugaVar.F;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objH);
            String str12 = n0aVar.f;
            String str13 = n0aVar.q;
            o37VarD = str13 != null ? t2d.d(str13) : null;
            Resources resources = context.getResources();
            switch (sjaVar.ordinal()) {
                case 0:
                    quantityString = resources.getQuantityString(R.plurals.notification_movie_releases_in_days, 1, 1);
                    quantityString.getClass();
                    break;
                case 1:
                    quantityString = resources.getQuantityString(R.plurals.notification_movie_releases_in_hours, 3, 3);
                    quantityString.getClass();
                    break;
                case 2:
                    quantityString = resources.getQuantityString(R.plurals.notification_movie_releases_in_hours, 1, 1);
                    quantityString.getClass();
                    break;
                case 3:
                    quantityString = resources.getQuantityString(R.plurals.notification_movie_releases_in_minutes, 30, 30);
                    quantityString.getClass();
                    break;
                case 4:
                    quantityString = context.getString(R.string.notification_movie_releasing);
                    quantityString.getClass();
                    break;
                case 5:
                    quantityString = resources.getQuantityString(R.plurals.notification_movie_released_hours_ago, 3, 3);
                    quantityString.getClass();
                    break;
                case 6:
                    quantityString = resources.getQuantityString(R.plurals.notification_movie_released_days_ago, 1, 1);
                    quantityString.getClass();
                    break;
                default:
                    qp3.c();
                    return null;
            }
            ugaVar.v = n0aVar;
            ugaVar.w = str12;
            ugaVar.x = o37VarD;
            ugaVar.y = quantityString;
            ugaVar.F = 1;
            Object objB = this.l.b(n0aVar, ugaVar);
            if (objB != obj) {
                n0aVar2 = n0aVar;
                str = str12;
                objH = objB;
            }
            return obj;
        }
        if (i2 == 1) {
            String str14 = ugaVar.y;
            o37VarD = ugaVar.x;
            String str15 = ugaVar.w;
            n0aVar2 = ugaVar.v;
            d26.N(objH);
            quantityString = str14;
            str = str15;
        } else {
            if (i2 == 2) {
                str4 = ugaVar.A;
                str8 = ugaVar.z;
                str7 = ugaVar.y;
                o37Var = ugaVar.x;
                str6 = ugaVar.w;
                n0aVar2 = ugaVar.v;
                d26.N(objH);
                rk3Var = (rk3) objH;
                str2 = str8;
                str5 = str7;
                str3 = str6;
                if (rk3Var != null && (strB = rk3Var.b()) != null) {
                    if (strB.length() <= 0) {
                        strB = null;
                    }
                    if (strB != null) {
                        str2 = strB;
                    }
                }
                if (rk3Var != null && (strA = rk3Var.a()) != null) {
                    if (strA.length() <= 0) {
                        strA = null;
                    }
                    if (strA != null) {
                        str4 = strA;
                    }
                }
                if (str2 == null) {
                    str9 = str4;
                    o37Var2 = o37Var;
                    bitmap = null;
                    if (str9 != null) {
                        ugaVar.v = n0aVar2;
                        ugaVar.w = str3;
                        ugaVar.x = o37Var2;
                        ugaVar.y = str5;
                        ugaVar.z = null;
                        ugaVar.A = null;
                        ugaVar.B = null;
                        ugaVar.C = bitmap;
                        ugaVar.F = 4;
                        objH = h(str9, ugaVar);
                        if (objH != obj) {
                            o37Var3 = o37Var2;
                            str11 = str3;
                            n0aVar4 = n0aVar2;
                        }
                    } else {
                        o37Var3 = o37Var2;
                        str10 = str3;
                        bitmap2 = null;
                    }
                    String str16 = n0aVar2.b;
                    Integer num = n0aVar2.c;
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(rv3.a("movie", this.g, str16, num != null ? String.valueOf(num.intValue()) : null, n0aVar2.d, false, 224)));
                    intent.setClass(this.a, MainActivity.class);
                    intent.setFlags(335544320);
                    k(("movie_" + n0aVar2.b).hashCode() & Integer.MAX_VALUE, intent, str10, str5, o37Var3, new lga(bitmap, bitmap2));
                    return woi.a;
                }
                ugaVar.v = n0aVar2;
                ugaVar.w = str3;
                ugaVar.x = o37Var;
                ugaVar.y = str5;
                ugaVar.z = null;
                ugaVar.A = null;
                ugaVar.B = str4;
                ugaVar.C = null;
                ugaVar.F = 3;
                objH = h(str2, ugaVar);
                if (objH != obj) {
                    o37Var2 = o37Var;
                    n0aVar3 = n0aVar2;
                    Bitmap bitmap3 = (Bitmap) objH;
                    str9 = str4;
                    bitmap = bitmap3;
                    n0aVar2 = n0aVar3;
                    if (str9 != null) {
                        ugaVar.v = n0aVar2;
                        ugaVar.w = str3;
                        ugaVar.x = o37Var2;
                        ugaVar.y = str5;
                        ugaVar.z = null;
                        ugaVar.A = null;
                        ugaVar.B = null;
                        ugaVar.C = bitmap;
                        ugaVar.F = 4;
                        objH = h(str9, ugaVar);
                        if (objH != obj) {
                            o37Var3 = o37Var2;
                            str11 = str3;
                            n0aVar4 = n0aVar2;
                        }
                    } else {
                        o37Var3 = o37Var2;
                        str10 = str3;
                        bitmap2 = null;
                    }
                    String str17 = n0aVar2.b;
                    Integer num2 = n0aVar2.c;
                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(rv3.a("movie", this.g, str17, num2 != null ? String.valueOf(num2.intValue()) : null, n0aVar2.d, false, 224)));
                    intent2.setClass(this.a, MainActivity.class);
                    intent2.setFlags(335544320);
                    k(("movie_" + n0aVar2.b).hashCode() & Integer.MAX_VALUE, intent2, str10, str5, o37Var3, new lga(bitmap, bitmap2));
                    return woi.a;
                }
                return obj;
            }
            if (i2 == 3) {
                str4 = ugaVar.B;
                str5 = ugaVar.y;
                o37Var2 = ugaVar.x;
                str3 = ugaVar.w;
                n0aVar3 = ugaVar.v;
                d26.N(objH);
                Bitmap bitmap4 = (Bitmap) objH;
                str9 = str4;
                bitmap = bitmap4;
                n0aVar2 = n0aVar3;
                if (str9 != null) {
                    ugaVar.v = n0aVar2;
                    ugaVar.w = str3;
                    ugaVar.x = o37Var2;
                    ugaVar.y = str5;
                    ugaVar.z = null;
                    ugaVar.A = null;
                    ugaVar.B = null;
                    ugaVar.C = bitmap;
                    ugaVar.F = 4;
                    objH = h(str9, ugaVar);
                    if (objH != obj) {
                        o37Var3 = o37Var2;
                        str11 = str3;
                        n0aVar4 = n0aVar2;
                    }
                    return obj;
                }
                o37Var3 = o37Var2;
                str10 = str3;
                bitmap2 = null;
                String str18 = n0aVar2.b;
                Integer num3 = n0aVar2.c;
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(rv3.a("movie", this.g, str18, num3 != null ? String.valueOf(num3.intValue()) : null, n0aVar2.d, false, 224)));
                intent3.setClass(this.a, MainActivity.class);
                intent3.setFlags(335544320);
                k(("movie_" + n0aVar2.b).hashCode() & Integer.MAX_VALUE, intent3, str10, str5, o37Var3, new lga(bitmap, bitmap2));
                return woi.a;
            }
            if (i2 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bitmap = ugaVar.C;
            str5 = ugaVar.y;
            o37Var3 = ugaVar.x;
            str11 = ugaVar.w;
            n0aVar4 = ugaVar.v;
            d26.N(objH);
        }
        bitmap2 = (Bitmap) objH;
        n0aVar2 = n0aVar4;
        str10 = str11;
        String str19 = n0aVar2.b;
        Integer num4 = n0aVar2.c;
        Intent intent4 = new Intent("android.intent.action.VIEW", Uri.parse(rv3.a("movie", this.g, str19, num4 != null ? String.valueOf(num4.intValue()) : null, n0aVar2.d, false, 224)));
        intent4.setClass(this.a, MainActivity.class);
        intent4.setFlags(335544320);
        k(("movie_" + n0aVar2.b).hashCode() & Integer.MAX_VALUE, intent4, str10, str5, o37Var3, new lga(bitmap, bitmap2));
        return woi.a;
        k3b k3bVar = (k3b) objH;
        str2 = (String) k3bVar.q;
        String str20 = (String) k3bVar.t;
        Integer num5 = n0aVar2.c;
        if (num5 != null) {
            int iIntValue = num5.intValue();
            wh9 wh9Var = wh9.t;
            String strX = ul8.x(this.g, n0aVar2.b);
            ugaVar.v = n0aVar2;
            ugaVar.w = str;
            ugaVar.x = o37VarD;
            ugaVar.y = quantityString;
            ugaVar.z = str2;
            ugaVar.A = str20;
            ugaVar.F = 2;
            qk3 qk3Var = (qk3) this.k;
            Object objM0 = leg.M0(ugaVar, new lk3(qk3Var, wh9Var, iIntValue, strX, null, (byte) 4), qk3Var.a, true, false);
            if (objM0 != obj) {
                String str21 = quantityString;
                str6 = str;
                str4 = str20;
                objH = objM0;
                str7 = str21;
                o37Var = o37VarD;
                str8 = str2;
                rk3Var = (rk3) objH;
                str2 = str8;
                str5 = str7;
                str3 = str6;
                if (rk3Var != null) {
                    if (strB.length() <= 0) {
                        strB = null;
                    }
                    if (strB != null) {
                        str2 = strB;
                    }
                }
                if (rk3Var != null) {
                    if (strA.length() <= 0) {
                        strA = null;
                    }
                    if (strA != null) {
                        str4 = strA;
                    }
                }
                if (str2 == null) {
                    str9 = str4;
                    o37Var2 = o37Var;
                    bitmap = null;
                    if (str9 != null) {
                        ugaVar.v = n0aVar2;
                        ugaVar.w = str3;
                        ugaVar.x = o37Var2;
                        ugaVar.y = str5;
                        ugaVar.z = null;
                        ugaVar.A = null;
                        ugaVar.B = null;
                        ugaVar.C = bitmap;
                        ugaVar.F = 4;
                        objH = h(str9, ugaVar);
                        if (objH != obj) {
                            o37Var3 = o37Var2;
                            str11 = str3;
                            n0aVar4 = n0aVar2;
                            bitmap2 = (Bitmap) objH;
                            n0aVar2 = n0aVar4;
                            str10 = str11;
                        }
                    } else {
                        o37Var3 = o37Var2;
                        str10 = str3;
                        bitmap2 = null;
                    }
                    String str110 = n0aVar2.b;
                    Integer num6 = n0aVar2.c;
                    Intent intent5 = new Intent("android.intent.action.VIEW", Uri.parse(rv3.a("movie", this.g, str110, num6 != null ? String.valueOf(num6.intValue()) : null, n0aVar2.d, false, 224)));
                    intent5.setClass(this.a, MainActivity.class);
                    intent5.setFlags(335544320);
                    k(("movie_" + n0aVar2.b).hashCode() & Integer.MAX_VALUE, intent5, str10, str5, o37Var3, new lga(bitmap, bitmap2));
                    return woi.a;
                }
                ugaVar.v = n0aVar2;
                ugaVar.w = str3;
                ugaVar.x = o37Var;
                ugaVar.y = str5;
                ugaVar.z = null;
                ugaVar.A = null;
                ugaVar.B = str4;
                ugaVar.C = null;
                ugaVar.F = 3;
                objH = h(str2, ugaVar);
                if (objH != obj) {
                    o37Var2 = o37Var;
                    n0aVar3 = n0aVar2;
                    Bitmap bitmap5 = (Bitmap) objH;
                    str9 = str4;
                    bitmap = bitmap5;
                    n0aVar2 = n0aVar3;
                    if (str9 != null) {
                        ugaVar.v = n0aVar2;
                        ugaVar.w = str3;
                        ugaVar.x = o37Var2;
                        ugaVar.y = str5;
                        ugaVar.z = null;
                        ugaVar.A = null;
                        ugaVar.B = null;
                        ugaVar.C = bitmap;
                        ugaVar.F = 4;
                        objH = h(str9, ugaVar);
                        if (objH != obj) {
                            o37Var3 = o37Var2;
                            str11 = str3;
                            n0aVar4 = n0aVar2;
                            bitmap2 = (Bitmap) objH;
                            n0aVar2 = n0aVar4;
                            str10 = str11;
                        }
                    } else {
                        o37Var3 = o37Var2;
                        str10 = str3;
                        bitmap2 = null;
                    }
                    String str111 = n0aVar2.b;
                    Integer num7 = n0aVar2.c;
                    Intent intent6 = new Intent("android.intent.action.VIEW", Uri.parse(rv3.a("movie", this.g, str111, num7 != null ? String.valueOf(num7.intValue()) : null, n0aVar2.d, false, 224)));
                    intent6.setClass(this.a, MainActivity.class);
                    intent6.setFlags(335544320);
                    k(("movie_" + n0aVar2.b).hashCode() & Integer.MAX_VALUE, intent6, str10, str5, o37Var3, new lga(bitmap, bitmap2));
                    return woi.a;
                }
            }
        } else {
            str3 = str;
            str4 = str20;
            o37Var = o37VarD;
            rk3Var = null;
            str5 = quantityString;
            if (rk3Var != null) {
                if (strB.length() <= 0) {
                    strB = null;
                }
                if (strB != null) {
                    str2 = strB;
                }
            }
            if (rk3Var != null) {
                if (strA.length() <= 0) {
                    strA = null;
                }
                if (strA != null) {
                    str4 = strA;
                }
            }
            if (str2 == null) {
                str9 = str4;
                o37Var2 = o37Var;
                bitmap = null;
                if (str9 != null) {
                    ugaVar.v = n0aVar2;
                    ugaVar.w = str3;
                    ugaVar.x = o37Var2;
                    ugaVar.y = str5;
                    ugaVar.z = null;
                    ugaVar.A = null;
                    ugaVar.B = null;
                    ugaVar.C = bitmap;
                    ugaVar.F = 4;
                    objH = h(str9, ugaVar);
                    if (objH != obj) {
                        o37Var3 = o37Var2;
                        str11 = str3;
                        n0aVar4 = n0aVar2;
                        bitmap2 = (Bitmap) objH;
                        n0aVar2 = n0aVar4;
                        str10 = str11;
                    }
                } else {
                    o37Var3 = o37Var2;
                    str10 = str3;
                    bitmap2 = null;
                }
                String str112 = n0aVar2.b;
                Integer num8 = n0aVar2.c;
                Intent intent7 = new Intent("android.intent.action.VIEW", Uri.parse(rv3.a("movie", this.g, str112, num8 != null ? String.valueOf(num8.intValue()) : null, n0aVar2.d, false, 224)));
                intent7.setClass(this.a, MainActivity.class);
                intent7.setFlags(335544320);
                k(("movie_" + n0aVar2.b).hashCode() & Integer.MAX_VALUE, intent7, str10, str5, o37Var3, new lga(bitmap, bitmap2));
                return woi.a;
            }
            ugaVar.v = n0aVar2;
            ugaVar.w = str3;
            ugaVar.x = o37Var;
            ugaVar.y = str5;
            ugaVar.z = null;
            ugaVar.A = null;
            ugaVar.B = str4;
            ugaVar.C = null;
            ugaVar.F = 3;
            objH = h(str2, ugaVar);
            if (objH != obj) {
                o37Var2 = o37Var;
                n0aVar3 = n0aVar2;
                Bitmap bitmap6 = (Bitmap) objH;
                str9 = str4;
                bitmap = bitmap6;
                n0aVar2 = n0aVar3;
                if (str9 != null) {
                    ugaVar.v = n0aVar2;
                    ugaVar.w = str3;
                    ugaVar.x = o37Var2;
                    ugaVar.y = str5;
                    ugaVar.z = null;
                    ugaVar.A = null;
                    ugaVar.B = null;
                    ugaVar.C = bitmap;
                    ugaVar.F = 4;
                    objH = h(str9, ugaVar);
                    if (objH != obj) {
                        o37Var3 = o37Var2;
                        str11 = str3;
                        n0aVar4 = n0aVar2;
                        bitmap2 = (Bitmap) objH;
                        n0aVar2 = n0aVar4;
                        str10 = str11;
                    }
                } else {
                    o37Var3 = o37Var2;
                    str10 = str3;
                    bitmap2 = null;
                }
                String str113 = n0aVar2.b;
                Integer num9 = n0aVar2.c;
                Intent intent8 = new Intent("android.intent.action.VIEW", Uri.parse(rv3.a("movie", this.g, str113, num9 != null ? String.valueOf(num9.intValue()) : null, n0aVar2.d, false, 224)));
                intent8.setClass(this.a, MainActivity.class);
                intent8.setFlags(335544320);
                k(("movie_" + n0aVar2.b).hashCode() & Integer.MAX_VALUE, intent8, str10, str5, o37Var3, new lga(bitmap, bitmap2));
                return woi.a;
            }
        }
        return obj;
    }
}
