from sentence_transformers import SentenceTransformer, util
import spacy
import logging

logger = logging.getLogger(__name__)

class NLPModels:
    def __init__(self):
        logger.info("Loading NLP models...")
        self.semantic_model = SentenceTransformer('all-MiniLM-L6-v2')
        try:
            self.nlp = spacy.load("en_core_web_sm")
        except Exception as e:
            logger.warning("Spacy model 'en_core_web_sm' not found. Ensure it is downloaded.")
            self.nlp = None

    def compute_similarity(self, text1: str, text2: str) -> float:
        embeddings1 = self.semantic_model.encode(text1, convert_to_tensor=True)
        embeddings2 = self.semantic_model.encode(text2, convert_to_tensor=True)
        cosine_scores = util.cos_sim(embeddings1, embeddings2)
        return float(cosine_scores[0][0])

    def setup_entities(self, text: str) -> list:
        if not self.nlp:
            return []
        doc = self.nlp(text)
        return [ent.text.lower() for ent in doc.ents]

nlp_engine = NLPModels()
