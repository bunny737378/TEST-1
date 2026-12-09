package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class l2f {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ l2f[] $VALUES;
    public static final l2f INTERMEDIATE_KEY_EXPIRED;
    public static final l2f INVALID_INTERMEDIATE_KEY;
    public static final l2f INVALID_INTERMEDIATE_KEY_SIGNATURE;
    public static final l2f INVALID_RESPONSE_PAYLOAD;
    public static final l2f INVALID_SIGNATURE_FORMAT;
    public static final l2f MISSING_REQUEST_TIME;
    public static final l2f MISSING_SIGNATURE;
    public static final l2f MISSING_SIGNED_PAYLOAD;
    public static final l2f PAYLOAD_SIGNATURE_MISMATCH;
    public static final l2f UNKNOWN;

    static {
        l2f l2fVar = new l2f("MISSING_SIGNATURE", 0);
        MISSING_SIGNATURE = l2fVar;
        l2f l2fVar2 = new l2f("MISSING_REQUEST_TIME", 1);
        MISSING_REQUEST_TIME = l2fVar2;
        l2f l2fVar3 = new l2f("MISSING_SIGNED_PAYLOAD", 2);
        MISSING_SIGNED_PAYLOAD = l2fVar3;
        l2f l2fVar4 = new l2f("INVALID_SIGNATURE_FORMAT", 3);
        INVALID_SIGNATURE_FORMAT = l2fVar4;
        l2f l2fVar5 = new l2f("INVALID_INTERMEDIATE_KEY_SIGNATURE", 4);
        INVALID_INTERMEDIATE_KEY_SIGNATURE = l2fVar5;
        l2f l2fVar6 = new l2f("INVALID_INTERMEDIATE_KEY", 5);
        INVALID_INTERMEDIATE_KEY = l2fVar6;
        l2f l2fVar7 = new l2f("INVALID_RESPONSE_PAYLOAD", 6);
        INVALID_RESPONSE_PAYLOAD = l2fVar7;
        l2f l2fVar8 = new l2f("INTERMEDIATE_KEY_EXPIRED", 7);
        INTERMEDIATE_KEY_EXPIRED = l2fVar8;
        l2f l2fVar9 = new l2f("PAYLOAD_SIGNATURE_MISMATCH", 8);
        PAYLOAD_SIGNATURE_MISMATCH = l2fVar9;
        l2f l2fVar10 = new l2f("UNKNOWN", 9);
        UNKNOWN = l2fVar10;
        l2f[] l2fVarArr = {l2fVar, l2fVar2, l2fVar3, l2fVar4, l2fVar5, l2fVar6, l2fVar7, l2fVar8, l2fVar9, l2fVar10};
        $VALUES = l2fVarArr;
        $ENTRIES = new ws4(l2fVarArr);
    }

    public static l2f valueOf(String str) {
        return (l2f) Enum.valueOf(l2f.class, str);
    }

    public static l2f[] values() {
        return (l2f[]) $VALUES.clone();
    }
}
