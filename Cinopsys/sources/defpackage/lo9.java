package defpackage;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class lo9 extends ojg implements vt5 {
    public final /* synthetic */ LinkedHashSet A;
    public final /* synthetic */ ap9 B;
    public final /* synthetic */ ym9 C;
    public final /* synthetic */ rm9 D;
    public final /* synthetic */ cmh E;
    public byte w;
    public /* synthetic */ wn9 x;
    public /* synthetic */ kt4 y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo9(boolean z, LinkedHashSet linkedHashSet, ap9 ap9Var, ym9 ym9Var, rm9 rm9Var, cmh cmhVar, ja3 ja3Var) {
        super(3, ja3Var);
        this.z = z;
        this.A = linkedHashSet;
        this.B = ap9Var;
        this.C = ym9Var;
        this.D = rm9Var;
        this.E = cmhVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        rm9 rm9Var = this.D;
        cmh cmhVar = this.E;
        lo9 lo9Var = new lo9(this.z, this.A, this.B, this.C, rm9Var, cmhVar, (ja3) obj3);
        lo9Var.x = (wn9) obj;
        lo9Var.y = (kt4) obj2;
        return lo9Var.x(woi.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x009d, code lost:
    
        if (r0 == r15) goto L28;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo9.x(java.lang.Object):java.lang.Object");
    }
}
