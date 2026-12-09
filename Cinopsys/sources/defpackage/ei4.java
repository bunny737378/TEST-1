package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class ei4 extends sj4 {
    public final /* synthetic */ vjk C;

    @md7
    private Boolean acknowledgeAbuse;

    @md7
    private String fileId;

    @md7
    private String includeLabels;

    @md7
    private String includePermissionsForView;

    @md7
    private Boolean supportsAllDrives;

    @md7
    private Boolean supportsTeamDrives;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei4(vjk vjkVar, String str) {
        super((gi4) vjkVar.q, "GET", "files/{fileId}", null, va5.class);
        this.C = vjkVar;
        qgl.x("Required parameter fileId must be specified.", str);
        this.fileId = str;
        oj8 oj8Var = this.v.a;
    }

    @Override // defpackage.yv5
    public final void c(String str, Object obj) {
        m(str, obj);
    }

    @Override // defpackage.sj4
    public final cw5 d() {
        String strConcat;
        gi4 gi4Var = (gi4) this.C.q;
        if ("media".equals(get("alt")) && this.B == null) {
            strConcat = gi4Var.b + "download/" + gi4Var.c;
        } else {
            strConcat = gi4Var.b.concat(gi4Var.c);
        }
        return new cw5(nsi.a(strConcat, this.x, this));
    }

    @Override // defpackage.sj4
    public final void j(String str, Object obj) {
        m("alt", "media");
    }

    public final InputStream o() {
        j("alt", "media");
        return g().b();
    }
}
