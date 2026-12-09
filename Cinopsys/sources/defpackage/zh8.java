package defpackage;

import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class zh8 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w = 0;
    public byte x;
    public final /* synthetic */ long y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh8(MainActivity mainActivity, long j, m7a m7aVar, e4a e4aVar, e4a e4aVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = mainActivity;
        this.y = j;
        this.A = m7aVar;
        this.B = e4aVar;
        this.C = e4aVar2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((zh8) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        Object obj4 = this.A;
        switch (b) {
            case 0:
                return new zh8((MainActivity) this.z, this.y, (m7a) obj4, (e4a) obj3, (e4a) obj2, ja3Var);
            default:
                zh8 zh8Var = new zh8((mqb) obj4, (s3h) obj3, this.y, (c3a) obj2, ja3Var);
                zh8Var.z = obj;
                return zh8Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0082, code lost:
    
        if (r8.b(r3, r21) == r5) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f6, code lost:
    
        if (r0 == r5) goto L45;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh8.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh8(mqb mqbVar, s3h s3hVar, long j, c3a c3aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = mqbVar;
        this.B = s3hVar;
        this.y = j;
        this.C = c3aVar;
    }
}
