package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends ojg implements ut5 {
    public Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public long x;
    public byte y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(uzg uzgVar, long j, c0h c0hVar, tzg tzgVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 4;
        this.z = uzgVar;
        this.x = j;
        this.A = c0hVar;
        this.B = tzgVar;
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
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
        }
        return ((d0) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        switch (b) {
            case 0:
                return new d0(this.A, this.x, (c3a) obj2, ja3Var, (byte) 0);
            case 1:
                return new d0((vp3) this.z, (wv0) this.A, (String) obj2, ja3Var);
            case 2:
                return new d0((n1d) this.z, (n1d) this.A, (z57) obj2, this.x, ja3Var);
            case 3:
                return new d0((fm7) this.A, (x3g) obj2, this.x, ja3Var);
            case 4:
                return new d0((uzg) this.z, this.x, (c0h) this.A, (tzg) obj2, ja3Var);
            case 5:
                return new d0(this.A, this.x, (c3a) obj2, ja3Var, (byte) 5);
            case 6:
                return new d0(this.A, this.x, (c3a) obj2, ja3Var, (byte) 6);
            default:
                return new d0((lei) obj2, ja3Var);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 1048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d0.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(fm7 fm7Var, x3g x3gVar, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.A = fm7Var;
        this.B = x3gVar;
        this.x = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(n1d n1dVar, n1d n1dVar2, z57 z57Var, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.z = n1dVar;
        this.A = n1dVar2;
        this.B = z57Var;
        this.x = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(vp3 vp3Var, wv0 wv0Var, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.z = vp3Var;
        this.A = wv0Var;
        this.B = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(lei leiVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 7;
        this.B = leiVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(Object obj, long j, c3a c3aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.x = j;
        this.B = c3aVar;
    }
}
