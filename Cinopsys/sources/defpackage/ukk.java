package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ukk extends s03 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ukk(byte b) {
        super((byte) 2);
        this.b = b;
    }

    @Override // defpackage.s03
    public final /* synthetic */ Object q() {
        switch (this.b) {
            case 0:
                return new vkk();
            case 1:
                return new xkk();
            case 2:
                return new pgl();
            default:
                return new rgl();
        }
    }
}
