package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class wxk extends jyk {
    public final /* synthetic */ byte w = 1;
    public final /* synthetic */ fvk x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wxk(eb2 eb2Var, xwk xwkVar, fvk fvkVar) {
        super((uyk) eb2Var.t, true);
        this.y = xwkVar;
        this.x = fvkVar;
        this.z = eb2Var;
    }

    @Override // defpackage.jyk
    public final void a() {
        switch (this.w) {
            case 0:
                jvk jvkVar = ((uyk) this.z).f;
                ual.p(jvkVar);
                jvkVar.getMaxUserProperties((String) this.y, this.x);
                break;
            default:
                jvk jvkVar2 = ((uyk) ((eb2) this.z).t).f;
                ual.p(jvkVar2);
                jvkVar2.onActivitySaveInstanceStateByScionActivityInfo((xwk) this.y, this.x, this.t);
                break;
        }
    }

    @Override // defpackage.jyk
    public final void b() {
        switch (this.w) {
            case 0:
                this.x.y(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wxk(uyk uykVar, String str, fvk fvkVar) {
        super(uykVar, true);
        this.y = str;
        this.x = fvkVar;
        Objects.requireNonNull(uykVar);
        this.z = uykVar;
    }
}
