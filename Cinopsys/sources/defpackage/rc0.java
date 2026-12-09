package defpackage;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.widget.RemoteViews;
import com.cinopsys.movieshows.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class rc0 {
    public final String a;
    public final AtomicBoolean b;
    public final AtomicBoolean c;
    public final rp1 d;
    public final p4 e;
    public final hc0 f;
    public final wtf g;
    public final f4b h;
    public final f4b i;
    public Map j;
    public final w97 k;
    public final n5g l;

    public rc0(p4 p4Var, hc0 hc0Var, Bundle bundle) {
        cy5 cy5Var = cy5.a;
        wtf wtfVarK = p4Var.k();
        this.a = dbg.K(hc0Var.a);
        this.b = new AtomicBoolean(true);
        this.c = new AtomicBoolean(false);
        this.d = rn3.d(Integer.MAX_VALUE, 6, null);
        this.e = p4Var;
        this.f = hc0Var;
        this.g = wtfVarK;
        if (dbg.b0(hc0Var)) {
            ds.i("If the AppWidgetSession is not created for a bound widget, you must provide a lambda action receiver");
            throw null;
        }
        pp6 pp6Var = pp6.H;
        this.h = new f4b(null, pp6Var);
        this.i = new f4b(bundle, pp6Var);
        this.j = np4.q;
        this.k = ick.i();
        this.l = o5g.a(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00fb, code lost:
    
        if (r3.b(r5) == r13) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x012e, code lost:
    
        if (r3.b(r5) == r13) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x013f, code lost:
    
        if (r3.b(r5) != r13) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0152, code lost:
    
        if (r3.b(r5) == r13) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object b(defpackage.rc0 r21, android.content.Context r22, defpackage.bo4 r23, defpackage.la3 r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc0.b(rc0, android.content.Context, bo4, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static Object c(rc0 rc0Var, Context context, Object obj, la3 la3Var) {
        oc0 oc0Var;
        d4a d4aVarC;
        d4a d4aVarC2;
        d4a d4aVarC3;
        String str = rc0Var.a;
        if (la3Var instanceof oc0) {
            oc0Var = (oc0) la3Var;
            int i = oc0Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                oc0Var.y = i - Integer.MIN_VALUE;
            } else {
                oc0Var = new oc0(rc0Var, la3Var);
            }
        } else {
            oc0Var = new oc0(rc0Var, la3Var);
        }
        Object objC = oc0Var.w;
        int i2 = oc0Var.y;
        woi woiVar = woi.a;
        woi woiVar2 = null;
        if (i2 == 0) {
            d26.N(objC);
            if (!(obj instanceof lc0)) {
                if (obj instanceof kc0) {
                    syf syfVarH = xyf.h();
                    d4a d4aVar = syfVarH instanceof d4a ? (d4a) syfVarH : null;
                    if (d4aVar == null || (d4aVarC2 = d4aVar.C(null, null)) == null) {
                        ds.r("Cannot create a mutable snapshot of a read-only snapshot");
                        return null;
                    }
                    try {
                        syf syfVarJ = d4aVarC2.j();
                        try {
                            rc0Var.i.setValue(((kc0) obj).a);
                            syf.q(syfVarJ);
                            d4aVarC2.w().x();
                            d4aVarC2.c();
                            return woiVar;
                        } catch (Throwable th) {
                            syf.q(syfVarJ);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        d4aVarC2.c();
                        throw th2;
                    }
                }
                if (obj instanceof jc0) {
                    syf syfVarH2 = xyf.h();
                    d4a d4aVar2 = syfVarH2 instanceof d4a ? (d4a) syfVarH2 : null;
                    if (d4aVar2 == null || (d4aVarC = d4aVar2.C(null, null)) == null) {
                        ds.r("Cannot create a mutable snapshot of a read-only snapshot");
                        return null;
                    }
                    try {
                        syf syfVarJ2 = d4aVarC.j();
                        try {
                            List list = (List) rc0Var.j.get(((jc0) obj).a);
                            if (list != null) {
                                Iterator it = list.iterator();
                                if (it.hasNext()) {
                                    throw null;
                                }
                                woiVar2 = woiVar;
                            }
                            syf.q(syfVarJ2);
                            d4aVarC.w().x();
                            d4aVarC.c();
                            if (woiVar2 == null) {
                                s06.k(Log.w("AppWidgetSession", cg5.r(new StringBuilder("Triggering Action("), ((jc0) obj).a, ") for session(", str, ") failed")));
                                return woiVar;
                            }
                        } catch (Throwable th3) {
                            syf.q(syfVarJ2);
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        d4aVarC.c();
                        throw th4;
                    }
                } else {
                    if (!(obj instanceof mc0)) {
                        throw new IllegalArgumentException("Sent unrecognized event type " + obj.getClass() + " to AppWidgetSession");
                    }
                    w97 w97Var = ((mc0) obj).a;
                    if (w97Var.c()) {
                        w97Var.s0();
                    }
                }
                return woiVar;
            }
            uj7 uj7Var = uj7.c;
            cy5 cy5Var = cy5.a;
            oc0Var.v = rc0Var;
            oc0Var.y = 1;
            objC = cy5Var.c(context, uj7Var, str, oc0Var);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rc0Var = oc0Var.v;
            d26.N(objC);
        }
        syf syfVarH3 = xyf.h();
        d4a d4aVar3 = syfVarH3 instanceof d4a ? (d4a) syfVarH3 : null;
        if (d4aVar3 == null || (d4aVarC3 = d4aVar3.C(null, null)) == null) {
            ds.r("Cannot create a mutable snapshot of a read-only snapshot");
            return null;
        }
        try {
            syf syfVarJ3 = d4aVarC3.j();
            try {
                rc0Var.h.setValue(objC);
                syf.q(syfVarJ3);
                d4aVarC3.w().x();
                d4aVarC3.c();
                return woiVar;
            } catch (Throwable th5) {
                syf.q(syfVarJ3);
                throw th5;
            }
        } catch (Throwable th6) {
            d4aVarC3.c();
            throw th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0088  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00a0 -> B:32:0x00a3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object e(defpackage.rc0 r9, java.util.ArrayList r10, defpackage.la3 r11) {
        /*
            boolean r0 = r11 instanceof defpackage.pc0
            if (r0 == 0) goto L13
            r0 = r11
            pc0 r0 = (defpackage.pc0) r0
            int r1 = r0.C
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.C = r1
            goto L18
        L13:
            pc0 r0 = new pc0
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.A
            int r1 = r0.C
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L37
            if (r1 != r3) goto L31
            int r9 = r0.z
            int r10 = r0.y
            java.util.List r1 = r0.x
            rc0 r2 = r0.w
            rc0 r4 = r0.v
            defpackage.d26.N(r11)
            goto La3
        L31:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r2
        L37:
            java.util.ArrayList r11 = defpackage.tb2.v(r11)
            int r1 = r10.size()
            r4 = 0
            r5 = r4
        L41:
            if (r5 >= r1) goto L51
            java.lang.Object r6 = r10.get(r5)
            int r5 = r5 + 1
            boolean r7 = r6 instanceof defpackage.jc0
            if (r7 == 0) goto L41
            r11.add(r6)
            goto L41
        L51:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r5 = r10.size()
            r6 = r4
        L5b:
            if (r6 >= r5) goto L6b
            java.lang.Object r7 = r10.get(r6)
            int r6 = r6 + 1
            boolean r8 = r7 instanceof defpackage.kc0
            if (r8 == 0) goto L5b
            r1.add(r7)
            goto L5b
        L6b:
            java.lang.Object r10 = defpackage.ql2.T0(r1)
            kc0 r10 = (defpackage.kc0) r10
            if (r10 == 0) goto L75
            android.os.Bundle r2 = r10.a
        L75:
            rc0 r10 = new rc0
            p4 r1 = r9.e
            hc0 r9 = r9.f
            r10.<init>(r1, r9, r2)
            int r9 = r11.size()
            r2 = r10
            r1 = r11
            r10 = r4
            r4 = r2
        L86:
            if (r10 >= r9) goto La5
            java.lang.Object r11 = r1.get(r10)
            jc0 r11 = (defpackage.jc0) r11
            r0.v = r4
            r0.w = r2
            r0.x = r1
            r0.y = r10
            r0.z = r9
            r0.C = r3
            java.lang.Object r11 = r2.f(r11, r0)
            jc3 r5 = defpackage.jc3.q
            if (r11 != r5) goto La3
            return r5
        La3:
            int r10 = r10 + r3
            goto L86
        La5:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc0.e(rc0, java.util.ArrayList, la3):java.lang.Object");
    }

    public final void a(Context context, Throwable th) {
        Log.e("GlanceAppWidget", "Error in Glance App Widget", th);
        AppWidgetManager.getInstance(context).updateAppWidget(this.f.a, new RemoteViews(context.getPackageName(), R.layout.glance_error_layout));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[Catch: vi2 -> 0x007e, TRY_LEAVE, TryCatch #0 {vi2 -> 0x007e, blocks: (B:13:0x002c, B:22:0x004b, B:25:0x005c, B:27:0x0064, B:18:0x003d, B:21:0x0044), top: B:34:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (c(r6, r1, r9, r0) == r4) goto L29;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0077 -> B:30:0x007a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(android.content.Context r7, defpackage.qxb r8, defpackage.la3 r9) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.aae
            if (r0 == 0) goto L13
            r0 = r9
            aae r0 = (defpackage.aae) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            aae r0 = new aae
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.y
            int r1 = r0.A
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r1 == 0) goto L41
            if (r1 == r3) goto L37
            if (r1 != r2) goto L30
            ip1 r7 = r0.x
            gt5 r8 = r0.w
            android.content.Context r1 = r0.v
            defpackage.d26.N(r9)     // Catch: defpackage.vi2 -> L7e
            goto L7a
        L30:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            r6 = 0
            return r6
        L37:
            ip1 r7 = r0.x
            gt5 r8 = r0.w
            android.content.Context r1 = r0.v
            defpackage.d26.N(r9)     // Catch: defpackage.vi2 -> L7e
            goto L5c
        L41:
            defpackage.d26.N(r9)
            rp1 r9 = r6.d     // Catch: defpackage.vi2 -> L7e
            ip1 r1 = new ip1     // Catch: defpackage.vi2 -> L7e
            r1.<init>(r9)     // Catch: defpackage.vi2 -> L7e
        L4b:
            r0.v = r7     // Catch: defpackage.vi2 -> L7e
            r0.w = r8     // Catch: defpackage.vi2 -> L7e
            r0.x = r1     // Catch: defpackage.vi2 -> L7e
            r0.A = r3     // Catch: defpackage.vi2 -> L7e
            java.lang.Object r9 = r1.a(r0)     // Catch: defpackage.vi2 -> L7e
            if (r9 == r4) goto L79
            r5 = r1
            r1 = r7
            r7 = r5
        L5c:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: defpackage.vi2 -> L7e
            boolean r9 = r9.booleanValue()     // Catch: defpackage.vi2 -> L7e
            if (r9 == 0) goto L7e
            java.lang.Object r9 = r7.c()     // Catch: defpackage.vi2 -> L7e
            r8.j(r9)     // Catch: defpackage.vi2 -> L7e
            r0.v = r1     // Catch: defpackage.vi2 -> L7e
            r0.w = r8     // Catch: defpackage.vi2 -> L7e
            r0.x = r7     // Catch: defpackage.vi2 -> L7e
            r0.A = r2     // Catch: defpackage.vi2 -> L7e
            java.lang.Object r9 = c(r6, r1, r9, r0)     // Catch: defpackage.vi2 -> L7e
            if (r9 != r4) goto L7a
        L79:
            return r4
        L7a:
            r5 = r1
            r1 = r7
            r7 = r5
            goto L4b
        L7e:
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc0.d(android.content.Context, qxb, la3):java.lang.Object");
    }

    public final Object f(Object obj, la3 la3Var) {
        Object objB = this.d.b(la3Var, obj);
        return objB == jc3.q ? objB : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(la3 la3Var) {
        qc0 qc0Var;
        mc0 mc0Var;
        if (la3Var instanceof qc0) {
            qc0Var = (qc0) la3Var;
            int i = qc0Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                qc0Var.y = i - Integer.MIN_VALUE;
            } else {
                qc0Var = new qc0(this, la3Var);
            }
        } else {
            qc0Var = new qc0(this, la3Var);
        }
        Object obj = qc0Var.w;
        int i2 = qc0Var.y;
        if (i2 == 0) {
            d26.N(obj);
            mc0 mc0Var2 = new mc0(new w97(this.k));
            qc0Var.v = mc0Var2;
            qc0Var.y = 1;
            Object objF = f(mc0Var2, qc0Var);
            Object obj2 = jc3.q;
            if (objF == obj2) {
                return obj2;
            }
            mc0Var = mc0Var2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mc0Var = qc0Var.v;
            d26.N(obj);
        }
        return mc0Var.a;
    }
}
