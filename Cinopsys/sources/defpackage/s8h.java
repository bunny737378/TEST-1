package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class s8h {
    public final yz a = bf3.a(0.0f);
    public final yz b = bf3.a(0.0f);
    public final yz c = bf3.a(0.0f);

    public final k3b a(mzf mzfVar, float f) {
        Integer numValueOf;
        yyf yyfVar = mzfVar.v;
        Iterator<E> it = yyfVar.iterator();
        Integer num = null;
        if (it.hasNext()) {
            numValueOf = Integer.valueOf(((xuf) it.next()).a);
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((xuf) it.next()).a);
                if (numValueOf.compareTo(numValueOf2) > 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        float fIntValue = numValueOf != null ? numValueOf.intValue() : -3.4028235E38f;
        Iterator<E> it2 = yyfVar.iterator();
        if (it2.hasNext()) {
            xuf xufVar = (xuf) it2.next();
            Integer numValueOf3 = Integer.valueOf(xufVar.a + xufVar.b);
            loop0: while (true) {
                num = numValueOf3;
                do {
                    if (!it2.hasNext()) {
                        break loop0;
                    }
                    xuf xufVar2 = (xuf) it2.next();
                    numValueOf3 = Integer.valueOf(xufVar2.a + xufVar2.b);
                } while (num.compareTo(numValueOf3) >= 0);
            }
        }
        float fIntValue2 = num != null ? num.intValue() : Float.MAX_VALUE;
        yz yzVar = this.a;
        float f2 = f / 2.0f;
        return new k3b(Integer.valueOf(ul8.R(zsk.t(((Number) yzVar.d()).floatValue() - f2, fIntValue, fIntValue2))), Integer.valueOf(ul8.R(zsk.t(((Number) this.b.d()).floatValue() + ((Number) yzVar.d()).floatValue() + f2, fIntValue, fIntValue2))));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(xuf xufVar, boolean z, ixa ixaVar, la3 la3Var) {
        o8h o8hVar;
        ixa ixaVar2;
        if (la3Var instanceof o8h) {
            o8hVar = (o8h) la3Var;
            int i = o8hVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                o8hVar.z = i - Integer.MIN_VALUE;
            } else {
                o8hVar = new o8h(this, la3Var);
            }
        } else {
            o8hVar = new o8h(this, la3Var);
        }
        o8h o8hVar2 = o8hVar;
        Object obj = o8hVar2.x;
        int i2 = o8hVar2.z;
        woi woiVar = woi.a;
        byte b = 1;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                z = o8hVar2.w;
                ixaVar = o8hVar2.v;
                d26.N(obj);
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ixaVar2 = o8hVar2.v;
                d26.N(obj);
            }
            ixaVar2.j(Boolean.FALSE);
            return woiVar;
        }
        d26.N(obj);
        if (z) {
            ixaVar.j(Boolean.TRUE);
            q8h q8hVar = new q8h(this, xufVar, ja3Var, (byte) 0);
            o8hVar2.v = ixaVar;
            o8hVar2.w = z;
            o8hVar2.z = 1;
            if (bv3.q(o8hVar2, q8hVar) != jc3Var) {
            }
        } else {
            q8h q8hVar2 = new q8h(this, xufVar, ja3Var, b);
            o8hVar2.v = null;
            o8hVar2.w = z;
            o8hVar2.z = 3;
            if (bv3.q(o8hVar2, q8hVar2) != jc3Var) {
                return woiVar;
            }
        }
        return jc3Var;
        Float f = new Float(0.0f);
        x3g x3gVarE0 = ayc.e0(1.0f, 260.0f, null, 4);
        o8hVar2.v = ixaVar;
        o8hVar2.w = z;
        o8hVar2.z = 2;
        if (yz.a(this.c, f, x3gVarE0, null, null, o8hVar2, 12) != jc3Var) {
            ixaVar2 = ixaVar;
            ixaVar2.j(Boolean.FALSE);
            return woiVar;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
    
        if (r6.b.f(r0, r8) == r5) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.xuf r7, defpackage.la3 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.r8h
            if (r0 == 0) goto L13
            r0 = r8
            r8h r0 = (defpackage.r8h) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            r8h r0 = new r8h
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.d26.N(r8)
            goto L63
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L31:
            xuf r7 = r0.v
            defpackage.d26.N(r8)
            goto L4e
        L37:
            defpackage.d26.N(r8)
            int r8 = r7.a
            float r8 = (float) r8
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r8)
            r0.v = r7
            r0.y = r4
            yz r8 = r6.a
            java.lang.Object r8 = r8.f(r0, r1)
            if (r8 == r5) goto L62
        L4e:
            int r7 = r7.b
            float r7 = (float) r7
            java.lang.Float r8 = new java.lang.Float
            r8.<init>(r7)
            r0.v = r2
            r0.y = r3
            yz r6 = r6.b
            java.lang.Object r6 = r6.f(r0, r8)
            if (r6 != r5) goto L63
        L62:
            return r5
        L63:
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s8h.c(xuf, la3):java.lang.Object");
    }
}
