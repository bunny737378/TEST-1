package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class va5 extends bw5 {

    @md7
    private Map<String, String> appProperties;

    @md7
    private a capabilities;

    @md7
    private th2 clientEncryptionDetails;

    @md7
    private b contentHints;

    @md7
    private List<r73> contentRestrictions;

    @md7
    private Boolean copyRequiresWriterPermission;

    @md7
    private zs3 createdTime;

    @md7
    private String description;

    @md7
    private xe4 downloadRestrictions;

    @md7
    private String driveId;

    @md7
    private Boolean explicitlyTrashed;

    @md7
    private Map<String, String> exportLinks;

    @md7
    private String fileExtension;

    @md7
    private String folderColorRgb;

    @md7
    private String fullFileExtension;

    @md7
    private Boolean hasAugmentedPermissions;

    @md7
    private Boolean hasThumbnail;

    @md7
    private String headRevisionId;

    @md7
    private String iconLink;

    @md7
    private String id;

    @md7
    private c imageMediaMetadata;

    @md7
    private Boolean inheritedPermissionsDisabled;

    @md7
    private Boolean isAppAuthorized;

    @md7
    private String kind;

    @md7
    private d labelInfo;

    @md7
    private bti lastModifyingUser;

    @md7
    private e linkShareMetadata;

    @md7
    private String md5Checksum;

    @md7
    private String mimeType;

    @md7
    private Boolean modifiedByMe;

    @md7
    private zs3 modifiedByMeTime;

    @md7
    private zs3 modifiedTime;

    @md7
    private String name;

    @md7
    private String originalFilename;

    @md7
    private Boolean ownedByMe;

    @md7
    private List<bti> owners;

    @md7
    private List<String> parents;

    @md7
    private List<String> permissionIds;

    @md7
    private List<Object> permissions;

    @md7
    private Map<String, String> properties;

    @md7
    @fc7
    private Long quotaBytesUsed;

    @md7
    private String resourceKey;

    @md7
    private String sha1Checksum;

    @md7
    private String sha256Checksum;

    @md7
    private Boolean shared;

    @md7
    private zs3 sharedWithMeTime;

    @md7
    private bti sharingUser;

    @md7
    private f shortcutDetails;

    @md7
    @fc7
    private Long size;

    @md7
    private List<String> spaces;

    @md7
    private Boolean starred;

    @md7
    private String teamDriveId;

    @md7
    private String thumbnailLink;

    @md7
    @fc7
    private Long thumbnailVersion;

    @md7
    private Boolean trashed;

    @md7
    private zs3 trashedTime;

    @md7
    private bti trashingUser;

    @md7
    @fc7
    private Long version;

    @md7
    private g videoMediaMetadata;

    @md7
    private Boolean viewedByMe;

    @md7
    private zs3 viewedByMeTime;

    @md7
    private Boolean viewersCanCopyContent;

    @md7
    private String webContentLink;

    @md7
    private String webViewLink;

    @md7
    private Boolean writersCanShare;

    public static final class a extends bw5 {

        @md7
        private Boolean canAcceptOwnership;

        @md7
        private Boolean canAccessViaGenAi;

        @md7
        private Boolean canAddChildren;

        @md7
        private Boolean canAddFolderFromAnotherDrive;

        @md7
        private Boolean canAddMyDriveParent;

        @md7
        private Boolean canChangeCopyRequiresWriterPermission;

        @md7
        private Boolean canChangeItemDownloadRestriction;

        @md7
        private Boolean canChangeSecurityUpdateEnabled;

        @md7
        private Boolean canChangeViewersCanCopyContent;

        @md7
        private Boolean canComment;

        @md7
        private Boolean canCopy;

        @md7
        private Boolean canDelete;

        @md7
        private Boolean canDeleteChildren;

        @md7
        private Boolean canDisableInheritedPermissions;

        @md7
        private Boolean canDownload;

        @md7
        private Boolean canEdit;

        @md7
        private Boolean canEnableInheritedPermissions;

        @md7
        private Boolean canListChildren;

        @md7
        private Boolean canModifyContent;

        @md7
        private Boolean canModifyContentRestriction;

        @md7
        private Boolean canModifyEditorContentRestriction;

        @md7
        private Boolean canModifyLabels;

        @md7
        private Boolean canModifyOwnerContentRestriction;

        @md7
        private Boolean canMoveChildrenOutOfDrive;

        @md7
        private Boolean canMoveChildrenOutOfTeamDrive;

        @md7
        private Boolean canMoveChildrenWithinDrive;

        @md7
        private Boolean canMoveChildrenWithinTeamDrive;

        @md7
        private Boolean canMoveItemIntoTeamDrive;

        @md7
        private Boolean canMoveItemOutOfDrive;

        @md7
        private Boolean canMoveItemOutOfTeamDrive;

        @md7
        private Boolean canMoveItemWithinDrive;

        @md7
        private Boolean canMoveItemWithinTeamDrive;

        @md7
        private Boolean canMoveTeamDriveItem;

        @md7
        private Boolean canReadDrive;

        @md7
        private Boolean canReadLabels;

        @md7
        private Boolean canReadRevisions;

        @md7
        private Boolean canReadTeamDrive;

        @md7
        private Boolean canRemoveChildren;

        @md7
        private Boolean canRemoveContentRestriction;

        @md7
        private Boolean canRemoveMyDriveParent;

        @md7
        private Boolean canRename;

        @md7
        private Boolean canShare;

        @md7
        private Boolean canStartApproval;

        @md7
        private Boolean canTrash;

        @md7
        private Boolean canTrashChildren;

        @md7
        private Boolean canUntrash;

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
        private String indexableText;

        @md7
        private a thumbnail;

        public static final class a extends bw5 {

            @md7
            private String image;

            @md7
            private String mimeType;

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
        private Float aperture;

        @md7
        private String cameraMake;

        @md7
        private String cameraModel;

        @md7
        private String colorSpace;

        @md7
        private Float exposureBias;

        @md7
        private String exposureMode;

        @md7
        private Float exposureTime;

        @md7
        private Boolean flashUsed;

        @md7
        private Float focalLength;

        @md7
        private Integer height;

        @md7
        private Integer isoSpeed;

        @md7
        private String lens;

        @md7
        private a location;

        @md7
        private Float maxApertureValue;

        @md7
        private String meteringMode;

        @md7
        private Integer rotation;

        @md7
        private String sensor;

        @md7
        private Integer subjectDistance;

        @md7
        private String time;

        @md7
        private String whiteBalance;

        @md7
        private Integer width;

        public static final class a extends bw5 {

            @md7
            private Double altitude;

            @md7
            private Double latitude;

            @md7
            private Double longitude;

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

    public static final class d extends bw5 {

        @md7
        private List<Object> labels;

        @Override // defpackage.bw5, defpackage.yv5
        /* JADX INFO: renamed from: a */
        public final yv5 clone() {
            return (d) super.clone();
        }

        @Override // defpackage.bw5, defpackage.yv5
        public final void c(String str, Object obj) {
            super.c(str, obj);
        }

        @Override // defpackage.bw5, defpackage.yv5, java.util.AbstractMap
        public final Object clone() {
            return (d) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: d */
        public final bw5 clone() {
            return (d) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: f */
        public final bw5 c(String str, Object obj) {
            super.c(str, obj);
            return this;
        }
    }

    public static final class e extends bw5 {

        @md7
        private Boolean securityUpdateEligible;

        @md7
        private Boolean securityUpdateEnabled;

        @Override // defpackage.bw5, defpackage.yv5
        /* JADX INFO: renamed from: a */
        public final yv5 clone() {
            return (e) super.clone();
        }

        @Override // defpackage.bw5, defpackage.yv5
        public final void c(String str, Object obj) {
            super.c(str, obj);
        }

        @Override // defpackage.bw5, defpackage.yv5, java.util.AbstractMap
        public final Object clone() {
            return (e) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: d */
        public final bw5 clone() {
            return (e) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: f */
        public final bw5 c(String str, Object obj) {
            super.c(str, obj);
            return this;
        }
    }

    public static final class f extends bw5 {

        @md7
        private String targetId;

        @md7
        private String targetMimeType;

        @md7
        private String targetResourceKey;

        @Override // defpackage.bw5, defpackage.yv5
        /* JADX INFO: renamed from: a */
        public final yv5 clone() {
            return (f) super.clone();
        }

        @Override // defpackage.bw5, defpackage.yv5
        public final void c(String str, Object obj) {
            super.c(str, obj);
        }

        @Override // defpackage.bw5, defpackage.yv5, java.util.AbstractMap
        public final Object clone() {
            return (f) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: d */
        public final bw5 clone() {
            return (f) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: f */
        public final bw5 c(String str, Object obj) {
            super.c(str, obj);
            return this;
        }
    }

    public static final class g extends bw5 {

        @md7
        @fc7
        private Long durationMillis;

        @md7
        private Integer height;

        @md7
        private Integer width;

        @Override // defpackage.bw5, defpackage.yv5
        /* JADX INFO: renamed from: a */
        public final yv5 clone() {
            return (g) super.clone();
        }

        @Override // defpackage.bw5, defpackage.yv5
        public final void c(String str, Object obj) {
            super.c(str, obj);
        }

        @Override // defpackage.bw5, defpackage.yv5, java.util.AbstractMap
        public final Object clone() {
            return (g) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: d */
        public final bw5 clone() {
            return (g) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: f */
        public final bw5 c(String str, Object obj) {
            super.c(str, obj);
            return this;
        }
    }

    static {
        mn3.h(r73.class);
    }

    @Override // defpackage.bw5, defpackage.yv5
    /* JADX INFO: renamed from: a */
    public final yv5 clone() {
        return (va5) super.clone();
    }

    @Override // defpackage.bw5, defpackage.yv5
    public final void c(String str, Object obj) {
        super.c(str, obj);
    }

    @Override // defpackage.bw5, defpackage.yv5, java.util.AbstractMap
    public final Object clone() {
        return (va5) super.clone();
    }

    @Override // defpackage.bw5
    /* JADX INFO: renamed from: d */
    public final bw5 clone() {
        return (va5) super.clone();
    }

    @Override // defpackage.bw5
    /* JADX INFO: renamed from: f */
    public final bw5 c(String str, Object obj) {
        super.c(str, obj);
        return this;
    }

    public final String h() {
        return this.id;
    }

    public final zs3 j() {
        return this.modifiedTime;
    }

    public final String l() {
        return this.name;
    }

    public final Map m() {
        return this.properties;
    }

    public final Long n() {
        return this.size;
    }

    public final void o(String str) {
        this.name = str;
    }

    public final void p(List list) {
        this.parents = list;
    }

    public final void q(Map map) {
        this.properties = map;
    }
}
