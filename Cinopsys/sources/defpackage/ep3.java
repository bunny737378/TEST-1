package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class ep3 extends ojg implements gt5 {
    public byte A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ mp3 C;
    public final /* synthetic */ ut5 D;
    public rc3 w;
    public Object x;
    public Serializable y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep3(boolean z, mp3 mp3Var, ut5 ut5Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.B = z;
        this.C = mp3Var;
        this.D = ut5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((ep3) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new ep3(this.B, this.C, this.D, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006e A[Catch: rc3 -> 0x00a9, TryCatch #1 {rc3 -> 0x00a9, blocks: (B:17:0x004a, B:37:0x00a6, B:20:0x0052, B:33:0x0089, B:21:0x0056, B:28:0x006e, B:30:0x0074, B:25:0x005f, B:35:0x0095), top: B:62:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f7  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a4, code lost:
    
        if (r15 != r12) goto L37;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r15) throws defpackage.rc3 {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep3.x(java.lang.Object):java.lang.Object");
    }
}
