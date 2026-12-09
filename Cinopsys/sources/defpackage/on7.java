package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class on7 extends ofc {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on7(he8 he8Var) {
        super(he8Var, bv3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1);
        this.z = (byte) 2;
    }

    @Override // defpackage.fd7
    public final Object get() {
        byte b = this.z;
        Object obj = this.t;
        switch (b) {
            case 0:
                return ((d5g) obj).getValue();
            case 1:
                return ((d5g) obj).getValue();
            case 2:
                return obj.getClass().getSimpleName();
            default:
                return ((d5g) obj).getValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ on7(Object obj, Class cls, String str, String str2, int i, byte b) {
        super(obj, cls, str, str2, i);
        this.z = b;
    }
}
