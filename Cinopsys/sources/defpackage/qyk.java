package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qyk extends jyk {
    public final /* synthetic */ byte w;
    public final /* synthetic */ xwk x;
    public final /* synthetic */ eb2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qyk(eb2 eb2Var, xwk xwkVar, byte b) {
        super((uyk) eb2Var.t, true);
        this.w = b;
        switch (b) {
            case 1:
                this.x = xwkVar;
                this.y = eb2Var;
                super((uyk) eb2Var.t, true);
                break;
            case 2:
                this.x = xwkVar;
                this.y = eb2Var;
                super((uyk) eb2Var.t, true);
                break;
            default:
                this.x = xwkVar;
                this.y = eb2Var;
                break;
        }
    }

    @Override // defpackage.jyk
    public final void a() {
        switch (this.w) {
            case 0:
                jvk jvkVar = ((uyk) this.y.t).f;
                ual.p(jvkVar);
                jvkVar.onActivityPausedByScionActivityInfo(this.x, this.t);
                break;
            case 1:
                jvk jvkVar2 = ((uyk) this.y.t).f;
                ual.p(jvkVar2);
                jvkVar2.onActivityStoppedByScionActivityInfo(this.x, this.t);
                break;
            default:
                jvk jvkVar3 = ((uyk) this.y.t).f;
                ual.p(jvkVar3);
                jvkVar3.onActivityDestroyedByScionActivityInfo(this.x, this.t);
                break;
        }
    }
}
