package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class mxk extends jyk {
    public final /* synthetic */ byte w;
    public final /* synthetic */ fvk x;
    public final /* synthetic */ uyk y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mxk(uyk uykVar, fvk fvkVar, byte b) {
        super(uykVar, true);
        this.w = b;
        switch (b) {
            case 1:
                this.x = fvkVar;
                Objects.requireNonNull(uykVar);
                this.y = uykVar;
                super(uykVar, true);
                break;
            case 2:
                this.x = fvkVar;
                Objects.requireNonNull(uykVar);
                this.y = uykVar;
                super(uykVar, true);
                break;
            default:
                this.x = fvkVar;
                Objects.requireNonNull(uykVar);
                this.y = uykVar;
                break;
        }
    }

    @Override // defpackage.jyk
    public final void a() {
        switch (this.w) {
            case 0:
                jvk jvkVar = this.y.f;
                ual.p(jvkVar);
                jvkVar.getGmpAppId(this.x);
                break;
            case 1:
                jvk jvkVar2 = this.y.f;
                ual.p(jvkVar2);
                jvkVar2.getCachedAppInstanceId(this.x);
                break;
            case 2:
                jvk jvkVar3 = this.y.f;
                ual.p(jvkVar3);
                jvkVar3.generateEventId(this.x);
                break;
            case 3:
                jvk jvkVar4 = this.y.f;
                ual.p(jvkVar4);
                jvkVar4.getCurrentScreenName(this.x);
                break;
            default:
                jvk jvkVar5 = this.y.f;
                ual.p(jvkVar5);
                jvkVar5.getCurrentScreenClass(this.x);
                break;
        }
    }

    @Override // defpackage.jyk
    public final void b() {
        byte b = this.w;
        fvk fvkVar = this.x;
        switch (b) {
            case 0:
                fvkVar.y(null);
                break;
            case 1:
                fvkVar.y(null);
                break;
            case 2:
                fvkVar.y(null);
                break;
            case 3:
                fvkVar.y(null);
                break;
            default:
                fvkVar.y(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mxk(uyk uykVar, fvk fvkVar, byte b, boolean z) {
        super(uykVar, true);
        this.w = b;
        this.x = fvkVar;
        this.y = uykVar;
    }
}
