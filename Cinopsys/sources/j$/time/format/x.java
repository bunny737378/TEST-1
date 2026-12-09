package j$.time.format;

import j$.time.DateTimeException;
import j$.time.ZoneId;
import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.Chronology;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQuery;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public final class x {
    public final TemporalAccessor a;
    public final DateTimeFormatter b;
    public int c;

    public x(TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        j$.time.chrono.p pVar = dateTimeFormatter.e;
        if (pVar != null) {
            Chronology chronology = (Chronology) temporalAccessor.e(j$.time.temporal.n.b);
            ZoneId zoneId = (ZoneId) temporalAccessor.e(j$.time.temporal.n.a);
            ChronoLocalDate chronoLocalDateI = null;
            pVar = Objects.equals(pVar, chronology) ? null : pVar;
            if (pVar != null) {
                if (pVar != null) {
                    if (temporalAccessor.i(ChronoField.EPOCH_DAY)) {
                        chronoLocalDateI = pVar.I(temporalAccessor);
                    } else if (pVar != j$.time.chrono.p.d || chronology != null) {
                        for (ChronoField chronoField : ChronoField.values()) {
                            if (chronoField.isDateBased() && temporalAccessor.i(chronoField)) {
                                throw new DateTimeException("Unable to apply override chronology '" + pVar + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + temporalAccessor);
                            }
                        }
                    }
                }
                temporalAccessor = new w(chronoLocalDateI, temporalAccessor, pVar, zoneId);
            }
        }
        this.a = temporalAccessor;
        this.b = dateTimeFormatter;
    }

    public final Long a(TemporalField temporalField) {
        int i = this.c;
        TemporalAccessor temporalAccessor = this.a;
        if (i <= 0 || temporalAccessor.i(temporalField)) {
            return Long.valueOf(temporalAccessor.j(temporalField));
        }
        return null;
    }

    public final Object b(TemporalQuery temporalQuery) {
        TemporalAccessor temporalAccessor = this.a;
        Object objE = temporalAccessor.e(temporalQuery);
        if (objE != null || this.c != 0) {
            return objE;
        }
        throw new DateTimeException("Unable to extract " + temporalQuery + " from temporal " + temporalAccessor);
    }

    public final String toString() {
        return this.a.toString();
    }
}
