public enum EvictionPolicyEnums {
    LRU {
        @Override
        public <K> EvictionPolicy<K> create() {
            return new LRUPolicy<>();
        }
    },
    FIFO {
        @Override
        public <K> EvictionPolicy<K> create() {
            throw new UnsupportedOperationException("FIFO policy is not implemented yet");
        }
    },
    LFU {
        @Override
        public <K> EvictionPolicy<K> create() {
            throw new UnsupportedOperationException("LFU policy is not implemented yet");
        }
    };

    public abstract <K> EvictionPolicy<K> create();
}
