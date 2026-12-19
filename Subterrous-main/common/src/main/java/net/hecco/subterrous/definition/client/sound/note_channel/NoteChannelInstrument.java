package net.hecco.subterrous.definition.client.sound.note_channel;

//public class NoteChannelInstrument {
//
//    private final String id;
//    private final NoteBlockInstrument instrument;
//    private final Supplier<SoundEvent> startSound;
//    private final Supplier<SoundEvent> sustainSound;
//    private final boolean sustainFade;
//    private final float releaseFadeAmount;
//    private final boolean startFade;
//
//    public NoteChannelInstrument(String id, NoteBlockInstrument instrument, Supplier<SoundEvent> startSound, Supplier<SoundEvent> sustainSound, boolean startFade, boolean sustainFade, float releaseFadeAmount) {
//        this.id = id;
//        this.instrument = instrument;
//        this.startSound = startSound;
//        this.sustainSound = sustainSound;
//        this.sustainFade = sustainFade;
//        this.releaseFadeAmount = releaseFadeAmount;
//        this.startFade = startFade;
//        NoteChannelBlockEntity.NOTE_BLOCK_TO_INSTRUMENT.put(instrument, this);
//    }
//
//    public String getId() {
//        return this.id;
//    }
//
//    public NoteBlockInstrument getNoteBlockInstrument() {
//        return this.instrument;
//    }
//
//    public SoundEvent getStartSound() {
//        return this.startSound.get();
//    }
//
//    public SoundEvent getSustainSound() {
//        return this.sustainSound.get();
//    }
//
//    public boolean sustainFade() {
//        return this.sustainFade;
//    }
//
//    public boolean startFade() {
//        return this.startFade;
//    }
//
//    public float getReleaseFadeAmount() {
//        return this.releaseFadeAmount;
//    }
//}
