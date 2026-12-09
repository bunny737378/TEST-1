package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fi4 extends sj4 {

    @md7
    private String corpora;

    @md7
    private String corpus;

    @md7
    private String driveId;

    @md7
    private Boolean includeItemsFromAllDrives;

    @md7
    private String includeLabels;

    @md7
    private String includePermissionsForView;

    @md7
    private Boolean includeTeamDriveItems;

    @md7
    private String orderBy;

    @md7
    private Integer pageSize;

    @md7
    private String pageToken;

    @md7
    private String q;

    @md7
    private String spaces;

    @md7
    private Boolean supportsAllDrives;

    @md7
    private Boolean supportsTeamDrives;

    @md7
    private String teamDriveId;

    @Override // defpackage.yv5
    public final void c(String str, Object obj) {
        m(str, obj);
    }

    public final void o() {
        n("files(id, name, modifiedTime, size, properties)");
    }

    public final void p() {
        this.pageSize = 100;
    }

    public final void q() {
        this.spaces = "appDataFolder";
    }
}
