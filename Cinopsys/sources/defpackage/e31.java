package defpackage;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class e31 {
    public final wv0 a;
    public final Map b;
    public final d5e c;
    public final zsg d;
    public final w7 e;
    public final uva f;

    public e31(wv0 wv0Var, Map map, d5e d5eVar, zsg zsgVar, w7 w7Var, uva uvaVar) {
        wv0Var.getClass();
        d5eVar.getClass();
        zsgVar.getClass();
        w7Var.getClass();
        uvaVar.getClass();
        this.a = wv0Var;
        this.b = map;
        this.c = d5eVar;
        this.d = zsgVar;
        this.e = w7Var;
        this.f = uvaVar;
        new ef8("BackgroundSyncRunner");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:38:0x009f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        b31 b31Var;
        y01 y01Var;
        elc elcVar;
        int i;
        Object obj;
        elc elcVar2;
        Object objJ0;
        if (la3Var instanceof b31) {
            b31Var = (b31) la3Var;
            int i2 = b31Var.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                b31Var.z = i2 - Integer.MIN_VALUE;
            } else {
                b31Var = new b31(this, la3Var);
            }
        } else {
            b31Var = new b31(this, la3Var);
        }
        Object objH = b31Var.x;
        int i3 = b31Var.z;
        wv0 wv0Var = this.a;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(objH);
            y01Var = (y01) ((et5) jk8.R(wv0Var, this.b)).b();
            b31Var.v = y01Var;
            b31Var.z = 1;
            objH = y01Var.h(b31Var);
            if (objH != jc3Var) {
            }
            return jc3Var;
        }
        if (i3 == 1) {
            y01Var = b31Var.v;
            d26.N(objH);
        } else {
            if (i3 == 2) {
                d26.N(objH);
                elcVar = (elc) objH;
                b31Var.v = null;
                b31Var.w = elcVar;
                b31Var.z = 3;
                i = elcVar.e;
                obj = woi.a;
                if (i > 0 && (objJ0 = this.d.j0(wv0Var, 3, b31Var)) == jc3Var) {
                    obj = objJ0;
                }
                if (obj != jc3Var) {
                    elcVar2 = elcVar;
                }
                return jc3Var;
            }
            if (i3 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            elcVar2 = b31Var.w;
            d26.N(objH);
        }
        int i4 = elcVar2.a;
        Objects.toString(wv0Var);
        return elcVar2.d ? y21.a : x21.a;
        if (!((Boolean) objH).booleanValue()) {
            return new z21("not authed");
        }
        b31Var.v = null;
        b31Var.z = 2;
        objH = y01Var.j(b31Var);
        if (objH != jc3Var) {
            elcVar = (elc) objH;
            b31Var.v = null;
            b31Var.w = elcVar;
            b31Var.z = 3;
            i = elcVar.e;
            obj = woi.a;
            if (i > 0) {
                obj = objJ0;
            }
            if (obj != jc3Var) {
                elcVar2 = elcVar;
                int i5 = elcVar2.a;
                Objects.toString(wv0Var);
                if (elcVar2.d) {
                }
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be A[PHI: r1 r13
      0x00be: PHI (r1v5 y01) = (r1v3 y01), (r1v6 y01) binds: [B:31:0x00bc, B:21:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x00be: PHI (r13v16 java.lang.Object) = (r13v14 java.lang.Object), (r13v1 java.lang.Object) binds: [B:31:0x00bc, B:21:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd A[PHI: r1 r13
      0x00dd: PHI (r1v7 y01) = (r1v5 y01), (r1v8 y01) binds: [B:35:0x00db, B:20:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r13v22 java.lang.Object) = (r13v21 java.lang.Object), (r13v1 java.lang.Object) binds: [B:35:0x00db, B:20:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f2 A[PHI: r1
      0x00f2: PHI (r1v9 y01) = (r1v5 y01), (r1v7 y01), (r1v7 y01), (r1v10 y01) binds: [B:33:0x00c4, B:37:0x00e3, B:39:0x00f0, B:19:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00fd A[PHI: r1 r13
      0x00fd: PHI (r1v11 y01) = (r1v9 y01), (r1v13 y01) binds: [B:41:0x00fb, B:18:0x0057] A[DONT_GENERATE, DONT_INLINE]
      0x00fd: PHI (r13v30 java.lang.Object) = (r13v29 java.lang.Object), (r13v1 java.lang.Object) binds: [B:41:0x00fb, B:18:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x010c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0115  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        if (((java.lang.Number) r13).longValue() != 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0132, code lost:
    
        if (r13 != r8) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x015c, code lost:
    
        if (r5.g0(r7, r2, r0) == r8) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.la3 r13) {
        /*
            Method dump skipped, instruction units count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e31.b(la3):java.lang.Object");
    }
}
