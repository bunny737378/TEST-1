package defpackage;

import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class ci8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ MainActivity y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ci8(MainActivity mainActivity, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = mainActivity;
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
        return ((ci8) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        MainActivity mainActivity = this.y;
        switch (b) {
            case 0:
                return new ci8(mainActivity, ja3Var, (byte) 0);
            default:
                return new ci8(mainActivity, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0097, code lost:
    
        if (r11 == r3) goto L36;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci8.x(java.lang.Object):java.lang.Object");
    }
}
