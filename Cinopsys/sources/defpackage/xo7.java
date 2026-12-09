package defpackage;

import android.os.Trace;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xo7 implements nm7 {
    public final /* synthetic */ fp7 a;
    public final /* synthetic */ cp7 b;
    public final /* synthetic */ fd7 c;
    public final /* synthetic */ s1b d;
    public final /* synthetic */ float e;
    public final /* synthetic */ hc3 f;
    public final /* synthetic */ f56 g;
    public final /* synthetic */ lo7 h;

    public xo7(fp7 fp7Var, cp7 cp7Var, fd7 fd7Var, s1b s1bVar, float f, hc3 hc3Var, f56 f56Var, lo7 lo7Var) {
        this.a = fp7Var;
        this.b = cp7Var;
        this.c = fd7Var;
        this.d = s1bVar;
        this.e = f;
        this.f = hc3Var;
        this.g = f56Var;
        this.h = lo7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [int[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [int] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [int] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v14, types: [int] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [int] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r1v6, types: [qv4] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int[]] */
    /* JADX WARN: Type inference failed for: r3v30, types: [int[]] */
    /* JADX WARN: Type inference failed for: r3v31, types: [iv] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [int[]] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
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
    @Override // defpackage.nm7
    public final xa9 a(om7 om7Var, long j) {
        j27 j27Var;
        boolean z;
        Integer numValueOf;
        lo7 lo7Var;
        Object obj;
        ?? K;
        xdg xdgVar = om7Var.t;
        fp7 fp7Var = this.a;
        fp7Var.u.getValue();
        boolean z2 = fp7Var.a || xdgVar.u0();
        ayc.o(j, dsa.q);
        cp7 cp7Var = this.b;
        if (cp7Var.d != null && g63.b(cp7Var.b, j) && cp7Var.c == xdgVar.b()) {
            j27 j27Var2 = cp7Var.d;
            j27Var2.getClass();
            j27Var = j27Var2;
        } else {
            cp7Var.b = j;
            cp7Var.c = xdgVar.b();
            j27 j27Var3 = (j27) cp7Var.a.p(om7Var, new g63(j));
            cp7Var.d = j27Var3;
            j27Var = j27Var3;
        }
        po7 po7Var = (po7) this.c.b();
        xdgVar.getLayoutDirection();
        s1b s1bVar = this.d;
        int iN0 = xdgVar.N0(s1bVar.b);
        xdgVar.getLayoutDirection();
        int iN1 = xdgVar.N0(s1bVar.d);
        int iN2 = xdgVar.N0(leg.U(s1bVar, xdgVar.getLayoutDirection()));
        int iG = (g63.g(j) - iN0) - iN1;
        long j2 = (((long) iN2) << 32) | (((long) iN0) & 4294967295L);
        int iN3 = xdgVar.N0(leg.T(s1bVar, xdgVar.getLayoutDirection()) + leg.U(s1bVar, xdgVar.getLayoutDirection()) + 0.0f);
        int iN4 = xdgVar.N0(s1bVar.d + s1bVar.b + 0.0f);
        z2a z2aVarH = tl8.h(po7Var, fp7Var.q, fp7Var.j);
        long jA = g63.a(j, h63.g(iN3, j), 0, h63.f(iN4, j), 0, 10);
        int iN5 = xdgVar.N0(this.e);
        boolean zU0 = xdgVar.u0();
        yo7 yo7Var = fp7Var.b;
        vo7 vo7Var = new vo7(fp7Var, z2aVarH, po7Var, j27Var, jA, true, om7Var, iG, j2, iN0, iN1, iN5, this.f, z2, yo7Var != null ? yo7Var.n : null, this.g, this.h);
        bi4 bi4Var = fp7Var.c;
        int[] iArr = (int[]) bi4Var.c;
        Object obj2 = bi4Var.g;
        iArr.getClass();
        if (iArr.length > 0) {
            z = false;
            numValueOf = Integer.valueOf(iArr[0]);
        } else {
            z = false;
            numValueOf = null;
        }
        int iU = v7h.U(po7Var, obj2, numValueOf != null ? numValueOf.intValue() : z);
        boolean zU1 = ze0.u0(iArr, iU);
        ?? r4 = iArr;
        if (!zU1) {
            ((qm7) bi4Var.h).b(iU);
            syf syfVarR = xw2.r();
            gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
            syf syfVarU = xw2.u(syfVarR);
            try {
                int[] iArr2 = (int[]) ((eb1) bi4Var.b).p(Integer.valueOf(iU), Integer.valueOf(iArr.length));
                xw2.x(syfVarR, syfVarU, gt5VarE);
                bi4Var.c = iArr2;
                ((c4b) bi4Var.d).i(bi4.b(iArr2));
                r4 = iArr2;
            } catch (Throwable th) {
                xw2.x(syfVarR, syfVarU, gt5VarE);
                throw th;
            }
        }
        ?? r2 = (int[]) bi4Var.e;
        int length = r4.length;
        int i = vo7Var.t;
        ?? r5 = r4;
        if (length != i) {
            ?? r3 = vo7Var.s;
            r3.m();
            ?? r10 = new int[i];
            ?? r11 = z;
            while (r11 < i) {
                if (r11 >= r4.length || (K = r4[r11]) == -1) {
                    K = r11 == 0 ? z : ck7.K(r10, ((long) r11) & 4294967295L) + 1;
                }
                r10[r11] = K;
                r3.p(K, r11);
                r11++;
            }
            r5 = r10;
        }
        int length2 = r2.length;
        ?? r6 = r2;
        if (length2 != i) {
            ?? r7 = new int[i];
            ?? r12 = z;
            while (r12 < i) {
                r7[r12] = r12 < r2.length ? r2[r12] : r12 == 0 ? z : r7[r12 - 1];
                r12++;
            }
            r6 = r7;
        }
        yo7 yo7VarL = ck7.L(vo7Var, Math.round((zU0 || !fp7Var.a) ? fp7Var.o : ((Number) ((c30) fp7Var.v.u).t.getValue()).floatValue()), r5, r6, true);
        fp7Var.f(yo7VarL, xdgVar.u0(), z);
        if (xdgVar.u0() || (lo7Var = yo7VarL.l) == null) {
            return yo7VarL;
        }
        Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
        try {
            p1a p1aVar = lo7Var.a;
            ?? r1 = lo7Var.b;
            if (p1aVar.f()) {
                yo7 yo7VarI = r1.i();
                int length3 = p1aVar.k.length;
                for (?? r13 = z; r13 < length3; r13++) {
                    int iT = p1aVar.k[r13];
                    int i2 = p1aVar.l[r13];
                    if (iT != Integer.MAX_VALUE && i2 != Integer.MIN_VALUE) {
                        int i3 = yo7VarI.a[r13];
                        List list = yo7VarI.n;
                        int size = list.size() - 1;
                        if (size < 0) {
                            obj = null;
                            break;
                        }
                        while (true) {
                            int i4 = size - 1;
                            obj = list.get(size);
                            if (((ap7) obj).e == r13) {
                                break;
                            }
                            if (i4 < 0) {
                                obj = null;
                                break;
                            }
                            size = i4;
                        }
                        ap7 ap7Var = (ap7) obj;
                        int iT2 = ap7Var != null ? ap7Var.a : -1;
                        while (iT != -1 && iT < i3) {
                            if (iT >= 0) {
                                om7Var.a(iT);
                            }
                            iT = r1.t(r13, iT);
                        }
                        if (iT2 != -1) {
                            while (iT2 != -1 && iT2 < i2) {
                                iT2 = r1.t(r13, iT2);
                                if (iT2 == -1 || iT2 > i2) {
                                    break;
                                }
                                if (iT2 >= 0) {
                                    om7Var.a(iT2);
                                }
                            }
                        }
                    }
                }
            }
            return yo7VarL;
        } finally {
            Trace.endSection();
        }
    }
}
