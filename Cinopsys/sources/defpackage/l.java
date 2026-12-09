package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends bw5 {

    @md7
    private Boolean appInstalled;

    @md7
    private Boolean canCreateDrives;

    @md7
    private Boolean canCreateTeamDrives;

    @md7
    private List<a> driveThemes;

    @md7
    private Map<String, List<String>> exportFormats;

    @md7
    private List<String> folderColorPalette;

    @md7
    private Map<String, List<String>> importFormats;

    @md7
    private String kind;

    @md7
    @fc7
    private Map<String, Long> maxImportSizes;

    @md7
    @fc7
    private Long maxUploadSize;

    @md7
    private b storageQuota;

    @md7
    private List<c> teamDriveThemes;

    @md7
    private bti user;

    public static final class a extends bw5 {

        @md7
        private String backgroundImageLink;

        @md7
        private String colorRgb;

        @md7
        private String id;

        @Override // defpackage.bw5, defpackage.yv5
        /* JADX INFO: renamed from: a */
        public final yv5 clone() {
            return (a) super.clone();
        }

        @Override // defpackage.bw5, defpackage.yv5
        public final void c(String str, Object obj) {
            super.c(str, obj);
        }

        @Override // defpackage.bw5, defpackage.yv5, java.util.AbstractMap
        public final Object clone() {
            return (a) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: d */
        public final bw5 clone() {
            return (a) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: f */
        public final bw5 c(String str, Object obj) {
            super.c(str, obj);
            return this;
        }
    }

    public static final class b extends bw5 {

        @md7
        @fc7
        private Long limit;

        @md7
        @fc7
        private Long usage;

        @md7
        @fc7
        private Long usageInDrive;

        @md7
        @fc7
        private Long usageInDriveTrash;

        @Override // defpackage.bw5, defpackage.yv5
        /* JADX INFO: renamed from: a */
        public final yv5 clone() {
            return (b) super.clone();
        }

        @Override // defpackage.bw5, defpackage.yv5
        public final void c(String str, Object obj) {
            super.c(str, obj);
        }

        @Override // defpackage.bw5, defpackage.yv5, java.util.AbstractMap
        public final Object clone() {
            return (b) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: d */
        public final bw5 clone() {
            return (b) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: f */
        public final bw5 c(String str, Object obj) {
            super.c(str, obj);
            return this;
        }
    }

    public static final class c extends bw5 {

        @md7
        private String backgroundImageLink;

        @md7
        private String colorRgb;

        @md7
        private String id;

        @Override // defpackage.bw5, defpackage.yv5
        /* JADX INFO: renamed from: a */
        public final yv5 clone() {
            return (c) super.clone();
        }

        @Override // defpackage.bw5, defpackage.yv5
        public final void c(String str, Object obj) {
            super.c(str, obj);
        }

        @Override // defpackage.bw5, defpackage.yv5, java.util.AbstractMap
        public final Object clone() {
            return (c) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: d */
        public final bw5 clone() {
            return (c) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: f */
        public final bw5 c(String str, Object obj) {
            super.c(str, obj);
            return this;
        }
    }

    static {
        mn3.h(a.class);
        mn3.h(c.class);
    }

    @Override // defpackage.bw5, defpackage.yv5
    /* JADX INFO: renamed from: a */
    public final yv5 clone() {
        return (l) super.clone();
    }

    @Override // defpackage.bw5, defpackage.yv5
    public final void c(String str, Object obj) {
        super.c(str, obj);
    }

    @Override // defpackage.bw5, defpackage.yv5, java.util.AbstractMap
    public final Object clone() {
        return (l) super.clone();
    }

    @Override // defpackage.bw5
    /* JADX INFO: renamed from: d */
    public final bw5 clone() {
        return (l) super.clone();
    }

    @Override // defpackage.bw5
    /* JADX INFO: renamed from: f */
    public final bw5 c(String str, Object obj) {
        super.c(str, obj);
        return this;
    }

    public final bti h() {
        return this.user;
    }
}
