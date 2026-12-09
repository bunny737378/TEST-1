package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wdl implements zi0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wdl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.zi0
    public final h78 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fsc fscVar = (fsc) obj2;
                nsk nskVar = new nsk((Object) fscVar, obj, (byte) 4);
                ts9 ts9VarA = ((zal) fscVar.t).a();
                nji njiVarT = nji.t(nskVar);
                ts9VarA.execute(njiVarT);
                return njiVarT;
            default:
                return leg.D0((h78) ((afl) obj2).d.get());
        }
    }
}
