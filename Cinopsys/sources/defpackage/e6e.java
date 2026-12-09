package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e6e implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mzf t;

    public /* synthetic */ e6e(mzf mzfVar, byte b) {
        this.q = b;
        this.t = mzfVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        mzf mzfVar = this.t;
        Integer num = (Integer) obj;
        num.getClass();
        switch (b) {
            case 0:
                xuf xufVar = (xuf) obj2;
                xufVar.getClass();
                mzfVar.put(num, xufVar);
                break;
            default:
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                mzfVar.put(num, bool);
                break;
        }
        return woiVar;
    }
}
