package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class di4 extends sj4 {

    @md7
    private Boolean enforceSingleParent;

    @md7
    private String fileId;

    @md7
    private Boolean supportsAllDrives;

    @md7
    private Boolean supportsTeamDrives;

    public di4(vjk vjkVar, String str) {
        super((gi4) vjkVar.q, "DELETE", "files/{fileId}", null, Void.class);
        qgl.x("Required parameter fileId must be specified.", str);
        this.fileId = str;
    }

    @Override // defpackage.yv5
    public final void c(String str, Object obj) {
        m(str, obj);
    }
}
